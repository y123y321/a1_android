package com.hn.library.network.a1;

import android.content.Context;

import com.hn.library.BuildConfig;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnPrefUtils;

import org.json.JSONObject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.interfaces.ECPublicKey;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

public final class A1ApiInterceptor implements Interceptor {
    private static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private static final String LOGIN_CHALLENGE = "/account/login/challenge";
    private static final String CONFIG = "/app/basic/config";
    private static final Set<String> ANONYMOUS_PATHS = new HashSet<>(Arrays.asList(
            CONFIG, LOGIN_CHALLENGE, "/account/verifycode/register", "/account/register/checkexist",
            "/app/basic/activedevice", "/app/basic/startad", "/app/basic/customerserviceconfig"));
    private static final Set<String> LOGIN_PROOF_PATHS = new HashSet<>(Arrays.asList(
            "/account/login/index", "/account/login/phone", "/account/login/accountlogin",
            "/account/login/phonepwd", "/account/login/phonecodepwd", "/account/login/thirdpartylogin",
            "/account/login/switchaccount", "/account/register/index"));
    private static final Pattern FIELD = Pattern.compile("form-data; name=\"([^\"]+)\"");
    private final Context context;

    public A1ApiInterceptor(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        HttpUrl url = original.url();
        if (!"POST".equals(original.method()) || !isApi(url)) return chain.proceed(original);
        if (!url.isHttps() && !(BuildConfig.DEBUG && !BuildConfig.A1_API_ORIGIN.isEmpty())) {
            throw new IOException("a1api requires HTTPS");
        }
        if (url.encodedQuery() != null) throw new IOException("a1api POST requires body parameters");

        try {
            JSONObject body = readParameters(original.body());
            body.remove("access_token");
            body.remove("sign");
            body.remove("timestamp");

            String path = url.encodedPath().toLowerCase(Locale.ROOT);
            String app = body.optString("public_app_flg");
            boolean proof = LOGIN_PROOF_PATHS.contains(path);
            String session = proof || ANONYMOUS_PATHS.contains(path)
                    ? "" : HnPrefUtils.getString(NetConstant.User.KEY_ID, "");
            if (proof) {
                JSONObject challengeBody = new JSONObject()
                        .put("public_app_flg", app)
                        .put("public_app_os", body.optString("public_app_os"))
                        .put("public_device_id", body.optString("public_device_id"));
                Request challengeRequest = new Request.Builder()
                        .url(url.resolve(LOGIN_CHALLENGE))
                        .post(RequestBody.create(JSON, challengeBody.toString()))
                        .build();
                String challenge;
                try (Response response = send(chain, challengeRequest, challengeBody, app, "")) {
                    JSONObject envelope = new JSONObject(response.body().string());
                    if (envelope.getInt("code") != 200) {
                        return response.newBuilder()
                                .request(original)
                                .body(ResponseBody.create(JSON, envelope.toString()))
                                .build();
                    }
                    challenge = envelope.getJSONObject("data").getString("challenge");
                }
                if (!challenge.matches("[a-f0-9]{64}")) throw new IOException("Invalid login challenge");
                KeyStore.PrivateKeyEntry key = DeviceSigningKey.load(context);
                String publicKey = DeviceSigningKey.base64Url(
                        DeviceSigningKey.point((ECPublicKey) key.getCertificate().getPublicKey()));
                String payload = "POST " + url.encodedPath() + "\n" + app + "\n" + url.host()
                        + "\n" + challenge + "\n" + publicKey;
                body.put("login_challenge", challenge);
                body.put("device_public_key", publicKey);
                body.put("login_signature", DeviceSigningKey.sign(key, payload));
            }
            return send(chain, original, body, app, session);
        } catch (IOException e) {
            throw e;
        } catch (Exception e) {
            throw new IOException("Unable to prepare a1api request", e);
        }
    }

    private Response send(Chain chain, Request original, JSONObject parameters, String app, String session)
            throws Exception {
        byte[] bytes = parameters.toString().getBytes(StandardCharsets.UTF_8);
        Request.Builder request = original.newBuilder().tag(A1ApiInterceptor.class, this)
                .post(RequestBody.create(JSON, bytes));
        sign(request, original.url(), bytes, app, session, "");
        return chain.proceed(request.build());
    }

    private void sign(Request.Builder request, HttpUrl url, byte[] bytes, String app, String session,
                      String responseKey) throws Exception {
        if (session.isEmpty()) return;
        String timestamp = Long.toString(System.currentTimeMillis() / 1000);
        String nonce = DeviceSigningKey.hex(DeviceSigningKey.randomBytes(16));
        String digest = DeviceSigningKey.hex(DeviceSigningKey.sha256(bytes));
        String payload = app + "\nPOST\n" + url.host() + "\n" + url.encodedPath() + "\n"
                + digest + "\n" + timestamp + "\n" + nonce + "\n" + session;
        if (!responseKey.isEmpty()) payload += "\n" + responseKey;
        KeyStore.PrivateKeyEntry key = DeviceSigningKey.load(context);
        request.header("X-Key-Id", session)
                .header("X-Timestamp", timestamp)
                .header("X-Nonce", nonce)
                .header("X-Signature", DeviceSigningKey.sign(key, payload));
    }

    public static Response guardResponse(Chain chain) throws IOException {
        Response response = chain.proceed(chain.request());
        if (chain.request().tag(A1ApiInterceptor.class) != null && response.isRedirect()) {
            return response.newBuilder().removeHeader("Location").build();
        }
        return response;
    }

    private boolean isApi(HttpUrl url) {
        HttpUrl base = HttpUrl.parse(NetConstant.getBaseHttpUrl());
        if (base == null || !base.scheme().equals(url.scheme()) || !base.host().equals(url.host())
                || base.port() != url.port()) {
            return false;
        }
        String path = url.encodedPath().toLowerCase(Locale.ROOT);
        return !path.startsWith("/notify/") && !path.startsWith("/h5/") && !path.startsWith("/inner/");
    }

    private JSONObject readParameters(RequestBody body) throws Exception {
        JSONObject parameters = new JSONObject();
        if (body == null) return parameters;
        if (body instanceof FormBody) {
            FormBody form = (FormBody) body;
            for (int i = 0; i < form.size(); i++) parameters.put(form.name(i), form.value(i));
        } else if (body instanceof MultipartBody) {
            MultipartBody multipart = (MultipartBody) body;
            for (MultipartBody.Part part : multipart.parts()) {
                String disposition = part.headers() == null ? "" : part.headers().get("Content-Disposition");
                Matcher field = FIELD.matcher(disposition == null ? "" : disposition);
                if (!field.matches()) throw new IOException("Unsupported a1api multipart field");
                Buffer value = new Buffer();
                part.body().writeTo(value);
                parameters.put(field.group(1), value.readUtf8());
            }
        } else if (body.contentType() != null && "json".equals(body.contentType().subtype())) {
            Buffer buffer = new Buffer();
            body.writeTo(buffer);
            parameters = new JSONObject(buffer.readUtf8());
        } else {
            throw new IOException("Unsupported a1api request body");
        }
        return parameters;
    }
}
