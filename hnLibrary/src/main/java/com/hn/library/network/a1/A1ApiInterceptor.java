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
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

public final class A1ApiInterceptor implements Interceptor {
    private static final MediaType JOSE = MediaType.parse(ApiJwe.MEDIA_TYPE);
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
    private final Context context;
    private final Object requestKeyLock = new Object();
    private ApiJwe.RequestKey requestKey;
    private HttpUrl requestKeyOrigin;
    private volatile long serverTimeOffset;

    public A1ApiInterceptor(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        HttpUrl url = original.url();
        if (!"POST".equals(original.method()) || !isAppPost(url)) return chain.proceed(original);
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
        if (CONFIG.equalsIgnoreCase(original.url().encodedPath())) {
            return bootstrap(chain, original, parameters);
        }
        ApiJwe.RequestKey key = getRequestKey(chain, original.url(), parameters);
        Response response = sendEncrypted(chain, original, parameters, app, session, key);
        if (response.code() != 409 || !isExpiredKey(response)) return response;
        response.close();
        synchronized (requestKeyLock) {
            if (requestKey == key) requestKey = null;
        }
        key = getRequestKey(chain, original.url(), parameters);
        return sendEncrypted(chain, original, parameters, app, session, key);
    }

    private boolean isExpiredKey(Response response) throws Exception {
        if (response.body() == null) return false;
        JSONObject envelope = new JSONObject(response.peekBody(4096).string());
        return envelope.optInt("code") == 409 && "请求密钥失效，请重新获取".equals(envelope.optString("msg"));
    }

    private Response bootstrap(Chain chain, Request original, JSONObject parameters) throws Exception {
        synchronized (requestKeyLock) {
            return fetchConfig(chain, original, parameters);
        }
    }

    private ApiJwe.RequestKey getRequestKey(Chain chain, HttpUrl url, JSONObject parameters) throws Exception {
        HttpUrl origin = url.resolve("/");
        synchronized (requestKeyLock) {
            if (requestKey != null && origin.equals(requestKeyOrigin)
                    && requestKey.expiresAt > now() + 5) {
                return requestKey;
            }
            JSONObject configBody = new JSONObject();
            Iterator<String> names = parameters.keys();
            while (names.hasNext()) {
                String name = names.next();
                if (name.startsWith("public_")) configBody.put(name, parameters.get(name));
            }
            Request config = new Request.Builder().url(url.resolve(CONFIG))
                    .post(RequestBody.create(JSON, configBody.toString())).build();
            try (Response response = fetchConfig(chain, config, configBody)) {
                if (!response.isSuccessful() || requestKey == null || !origin.equals(requestKeyOrigin)) {
                    throw new IOException("Unable to obtain a1api request key");
                }
                return requestKey;
            }
        }
    }

    private Response fetchConfig(Chain chain, Request original, JSONObject parameters) throws Exception {
        ApiJwe jwe = new ApiJwe();
        Request config = original.newBuilder().tag(A1ApiInterceptor.class, this)
                .header("X-Response-Key", jwe.responseKey)
                .post(RequestBody.create(JSON, parameters.toString())).build();
        Response response = decrypt(chain.proceed(config), jwe);
        try {
            JSONObject envelope = new JSONObject(response.peekBody(Long.MAX_VALUE).string());
            if (envelope.optInt("code") == 200) {
                JSONObject data = envelope.getJSONObject("data");
                ApiJwe.RequestKey key = new ApiJwe.RequestKey(data.getJSONObject("request_encryption"));
                serverTimeOffset = key.expiresAt - 300 - System.currentTimeMillis() / 1000;
                requestKey = key;
                requestKeyOrigin = original.url().resolve("/");
                // Keep the temporary key out of app config storage and diagnostics.
                data.remove("request_encryption");
                Response clean = response.newBuilder()
                        .body(ResponseBody.create(JSON, envelope.toString())).build();
                response.close();
                return clean;
            }
            return response;
        } catch (Exception e) {
            response.close();
            throw e;
        }
    }

    private Response sendEncrypted(Chain chain, Request original, JSONObject parameters, String app,
                                   String session, ApiJwe.RequestKey key) throws Exception {
        ApiJwe jwe = new ApiJwe();
        long timestamp = now();
        byte[] bytes = jwe.encrypt(key, parameters, original.url().host(), original.url().encodedPath(), timestamp);
        Request.Builder request = original.newBuilder().tag(A1ApiInterceptor.class, this)
                .header("X-Response-Key", jwe.responseKey)
                .post(RequestBody.create(JOSE, bytes));
        sign(request, original.url(), bytes, app, session, jwe.responseKey, timestamp);
        return decrypt(chain.proceed(request.build()), jwe);
    }

    private Response decrypt(Response response, ApiJwe jwe) throws Exception {
        try (Response encrypted = response) {
            ResponseBody body = encrypted.body();
            MediaType type = body == null ? null : body.contentType();
            if (type == null || !ApiJwe.MEDIA_TYPE.equals(type.type() + "/" + type.subtype())) {
                throw new IOException("a1api response must use application/jose");
            }
            byte[] json = jwe.decrypt(body.string());
            return encrypted.newBuilder()
                    .header("Content-Type", JSON.toString())
                    .removeHeader("Content-Length")
                    .body(ResponseBody.create(JSON, json)).build();
        }
    }

    private long now() {
        return System.currentTimeMillis() / 1000 + serverTimeOffset;
    }

    private void sign(Request.Builder request, HttpUrl url, byte[] bytes, String app, String session,
                      String responseKey, long time) throws Exception {
        if (session.isEmpty()) return;
        String timestamp = Long.toString(time);
        String nonce = DeviceSigningKey.hex(DeviceSigningKey.randomBytes(16));
        String digest = DeviceSigningKey.hex(DeviceSigningKey.sha256(bytes));
        String payload = app + "\nPOST\n" + url.host() + "\n" + url.encodedPath() + "\n"
                + digest + "\n" + timestamp + "\n" + nonce + "\n" + session;
        payload += "\n" + responseKey;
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

    public static boolean isAppPost(HttpUrl url) {
        HttpUrl base = HttpUrl.parse(NetConstant.getBaseHttpUrl());
        if (base == null || !base.scheme().equals(url.scheme()) || !base.host().equals(url.host())
                || base.port() != url.port()) {
            return false;
        }
        String path = url.encodedPath().toLowerCase(Locale.ROOT);
        return !path.startsWith("/notify/") && !path.startsWith("/h5/") && !path.startsWith("/inner/");
    }

    private JSONObject readParameters(RequestBody body) throws Exception {
        if (body == null) return new JSONObject();
        if (body.contentType() == null || !"json".equals(body.contentType().subtype())) {
            throw new IOException("Unsupported a1api request body");
        }
        Buffer buffer = new Buffer();
        body.writeTo(buffer);
        return new JSONObject(buffer.readUtf8());
    }
}
