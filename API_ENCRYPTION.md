# Android 与 a1api 对接

当前应用标识为 `cat`。OkGo 的业务 POST 使用无版本前缀的 API 路径。客户端从 `POST /app/basic/config` 获取短期 JWE 请求密钥，通过 `POST /account/login/challenge` 获取一次性登录挑战。登录、注册和切换账号携带 Android Keystore 的 P-256 设备证明。登录成功后用返回的 `key_id` 及同一设备密钥签名已登录请求。

发送前先生成 JWE Compact，根据实际发送的字节进行会话签名。临时响应公钥随请求发送，客户端解密后再交给 OkGo 回调。请求密钥按 `expires_at` 更新。服务端明确返回请求密钥失效时，客户端换钥并重新生成报文。

登录后的客服从 `POST /support/entry` 获取短时一次性票据。WebView 打开同源 HTTPS 地址，客服页面负责兑换票据。现有协议页使用 API 域名下的 `/agreement/cat/<agreement_flg>.html`。

App 内应用名称使用 `POST /app/basic/config` 的 `data.app_name`，随启动配置缓存。首次启动在同意隐私政策后获取配置，缺少缓存或名称为空时显示「应用」。Android 安装标签为「应用」，协议正文由运营维护。

正式环境使用 HTTPS。构建可通过 `-Pa1ApiOrigin=https://<目标域名>` 指定目标环境。调试包可通过 `-Pa1DebugApiOrigin=http://a1api.localhost` 指定本机开发 API，设备须能访问该地址。协议和客服 WebView 使用 HTTPS 联调。

源码入口

- `hnLibrary/src/main/java/com/hn/library/network/a1/A1ApiInterceptor.java`
- `hnLibrary/src/main/java/com/hn/library/network/a1/DeviceSigningKey.java`
- `hnLibrary/src/main/java/com/hn/library/network/a1/ApiJwe.java`
- `hnLibrary/src/main/java/com/hn/library/okgocallback/JsonCallback.java`

服务端协议见工作区《客户端请求与响应加密》的 a1api 部分。以下旧文档供对照旧安装包。

## 验收记录

| 环境 | 结果 |
| --- | --- |
| 构建 | JDK 17、Gradle 7.5、AGP 7.4.2，使用仓库默认的 JVM 参数构建 `:app:assembleBPOUR001Debug` 与 `:app:assembleBPOUR001Release` 均通过。用 `aapt dump badging` 确认两个 APK 的应用显示名均为「应用」。 |
| Android 13 模拟器 | Debug APK 在隔离 HTTPS 上完成取钥、挑战、固定验证码登录和密码登录。主界面的账号资料和普通红包列表使用签名请求，均返回 HTTP 200 和 `application/jose`。 |
| 登录与会话 | 隔离 HTTPS 验证游客注册、设备证明、切换账号、会话轮换、改密和退出。TaiyiForge 覆盖短信注册、登录、绑定和换绑的服务端流程。扫描 Android 源码已无本机号码一键登录和第三方登录 API 调用，已登录手机号绑定入口仍可独立使用。 |
| JWE | 使用 Android Java 加密类验证取钥、加密挑战、拒绝重复报文和拒绝不匹配的响应接收方。Android 界面实测包含加密的登录和带会话签名的业务请求。 |
| 客服 | 模拟器从「我的 → 专属客服」打开 WebView。签名的 `POST /support/entry`、H5 页面、票据兑换、发消息和消息列表均返回 HTTP 200。测试消息已写入独立库，重新打开客服后在 WebView 中可见。隔离接口回归覆盖 Secure／HttpOnly Cookie 和一次性票据。登录失败弹窗仅在已有签名会话时提供新客服入口，无会话时正常显示登录失败原因。 |
| 协议 | 模拟器从登录页打开 `cat` 用户协议与隐私政策，两个 HTTPS 页面均渲染正文。另通过本地 HTTP 核对了 13 个协议 URI、应用目录和 13 个详情页。 |
| App 内名称 | 本机 `cat` 配置返回「猫儿」。Android 13 模拟器在隔离 HTTPS 读取服务端返回的「回归应用」并显示在「关于我们」，启动配置追踪号 `737749c0bfeee0befcde802c6720e090`。清空应用数据后，首次隐私提示显示「应用」。 |
| 房间活动横幅 | 普通房和直播房继续使用 `POST /user/activity/list`，参数 `show_turntable=N`。Android 13 模拟器进入普通房后渲染横幅，图片和点击打开的 HTTPS WebView 页面均返回 200。横幅请求追踪号 `8678def5672a78960315f14e89f1d112`。 |
| 房间成员列表 | 普通房和直播房继续通过 `POST /live/room/roomUserList` 和 `POST /live/room/roomVipUserList` 读取普通成员和贵宾席。隔离签名 JWE 复验 `room_id=201,page=1,pagesize=20`，HTTP 和业务码均为 200。Android 13 模拟器在普通房切换两个标签并显示对应成员，追踪号分别为 `b32c938eb7b8dd3f46018a48f42fea17`、`39609f964951d9c455b375b198cb8c64`。 |
| 保留业务 | 隔离测试通过资料和社交、房间和麦位、消息、送礼、充值套餐可见性、提现试算及申请。主界面已移除已下线的随机奖励、召回奖励和音乐游戏启动请求。模拟器使用合成白名单公会的会长账号开启、撤销成员发红包权限，两次签名请求均成功。成员徽标即时更新，重新打开成员页仍反映保存状态，隔离库最终值为 0。 |
| 每日推荐进房 | 修复后重建隔离 HTTPS。按 `cat` Android 3.1.1 的原签名 JWE 请求复验，无业务参数，HTTP 与业务码均为 200，`data.list` 返回 `room_id=0`，追踪号 `938531dda9481fc26e78c8d22ed25b5c`。Android 13 模拟器主界面自动调用成功，空候选时未弹推荐页，追踪号 `9e682766334f6d103f0b5ece581d4c9a`。另在隔离库设置合成候选房 203，模拟器显示推荐卡并成功进房，推荐请求追踪号 `d017eb1207a3568b1404aa9d917a8bc0`，进房请求追踪号 `85d2912a3806917fb390d8aa087bf871`。 |
| TaiyiForge | `taiyi verify php85-phalcon524` 已通过。2026-12-11 重跑 `python3 .taiyi/php/core-business.py` 退出码为 0。PAY-01 入账失败回滚并重试恢复，PAY-02 并发回调仅入账一次，均通过。测试使用合成数据及服务替身。 |

### 待补验收

- 目标 HTTPS 域名和证书。本机 `a1api.localhost` 无 443 监听，模拟器联调使用临时证书和独立 MySQL、Redis。发布构建须传入已部署 a1api 的目标域名，并复验客服和协议 WebView。
- 实体 Android Keystore、换机、短信渠道实发、实际 TIM 投递与双端音视频。隔离 APK 暂停了 TIM 客户端服务，避免测试凭据触发重新登录。
- 原生首充活动。Android 进房调用 `POST /payment/recharge/firstRechargeActivity`，无业务参数，当前隔离 HTTPS 返回 404。原界面需服务端按旧契约返回活动有效状态、倒计时、未达档位与奖励、可用支付方式。待原规则落实后再复验首充弹窗和入口。
- 协议正文由运营在目标环境维护。目标库以发布包实际连接的 `a1api` 部署为准，按 `app_list.app_flg=cat` 定位 `agreement` 记录。本地开发库有 10 份正文包含「YA星球」，上一轮在隔离库使用临时文案验证了页面随正文更新。旧后台「操作 → 协议管理」的编辑入口为 `operation/agreement/edit`，模型使用 `voice_api` 连接。新 Laravel/Vue 后台暂未找到协议编辑入口，运营需在实际发布流程中确认写入目标库的编辑入口，再通过目标 HTTPS 的协议目录和正文核对。目标域名和生产正文待运营验收。
- 保留业务接口。下表前三条路径在新隔离 HTTPS 实例按客户端参数重跑签名 JWE POST，均收到 HTTP 404，响应为 HTML，未返回业务码和追踪头。工作区的旧 `api` 和当前 `a1api` 都缺少等价入口，这三条待服务端按原业务契约交付后复验。每日推荐进房已通过隔离复验。

| 路径 | Android 入口 | 业务参数 | 响应读取和失败表现 |
| --- | --- | --- | --- |
| `/live/rank/loveRankingList2` | 全站或房间榜单的爱榜页，由 `HnRoomRankLoveFragment` 调用 `HnRankBiz.getRankLoveData`。 | `room_id`（全站为 `0`），`day`（今天 `0`、昨天 `1`），`level`（`lv1` 至 `lv3`），`page` 从 1 开始，`pagesize=20`。复验用了全站今日 `lv2` 首页。 | `HnRoomRankLoveModel` 读取 `data.rows` 中的礼物、送礼者、收礼者和时间，按 `data.pagetotal` 或本页条数决定能否继续加载。请求失败进入分页失败回调。现有 `/live/rank/loveRankingList` 上限 50 条，缺少分级和分页。 |
| `/user/Organization/userRoomList` | `HnRoomFragment` 和 `LiveRoomFragment` 在指定推荐房的麦位音量回调中取目标用户，在房间可见、`top_recommend_room_flg=Y` 且满足 30 秒间隔时调用。 | `to_user_id` 为麦位用户，本地复验用合成用户 `601`。 | `HnRecommendRoomModel` 读取 `data.list` 中的 `room_id`、`room_number`、`room_name` 和 `room_cover`。有数据才显示同公会房间，失败时不弹出。 |
| `/user/profile/accredits` | 「我的 → 编辑资料」检查动态头像权益，房间全站广播弹窗恢复时检查广播券。 | 无业务参数，服务端按签名会话识别用户。 | `HnAccreditsModel` 读取 `data.accredits`，按 `category` 选择 `dynamic_avatar` 或 `broadcast`，读取 `items[].number` 和 `expire_time`，广播券详情还读取 `name` 和 `unit`。请求失败时隐藏对应权益。 |
| `/live/room/recommendEnterRoom` | 登录后主界面的每日推荐检查，由 `HnRoomBiz.getDailyRoomRecommend` 发起。 | 无业务参数。 | `HnRoomRecommendDailyBean` 读取 `data.list` 中的房间 ID、名称、封面及用户昵称、性别。已实测空候选时留在主界面，有效候选时打开推荐页并可进房。 |

真实支付下单、上游查单和实名认证沙箱按验收约定忽略。

# 历史接口协议


本文档根据当前 Android 源码整理，供其他 App 复现接口请求、签名、密码加密和响应解密流程使用。

## 1. 协议概览

主接口链路包含以下处理。

1. URL 增加 defenseSign 防伪参数。
2. OkGo 请求统一追加公共参数。
3. sign 使用 MD5 计算。
4. 密码字段使用 AES-CBC 加密后再做 Base64。
5. 普通 Java Bean 响应先尝试 AES-CBC 解密，再尝试 zlib 解压，最后解析 JSON。
6. 业务参数整体保持表单参数或 multipart 参数格式，代码没有统一的整包 AES 加密。

主链路代码位置如下。

- hnLibrary/src/main/java/com/hn/library/config/NetConstant.java
- hnLibrary/src/main/java/com/hn/library/okgocallback/JsonCallback.java
- hnLibrary/src/main/java/com/hn/library/utils/AESCBCUtil.java
- hnLibrary/src/main/java/com/hn/library/okgocallback/JsonConvert.java

## 2. 密钥和常量

当前源码中的固定常量如下。

| 用途 | 常量 | 当前值 |
| --- | --- | --- |
| 普通响应 AES 密钥 | AES_KEY | jLPxjtrryxNMF3fP |
| 普通响应 AES IV | AES_IV | aI0noh23QBCVYk0T |
| 密码 AES 密钥 | AES_KEY_PWD | 12e2a553b9f5c3bb |
| 密码 AES IV | AES_IV_PWD | a9144c9a0f920867 |
| 公共参数签名密钥 | MD5_KEY | uLBXpSzmX%2kUjS3+dI |
| URL 防伪签名密钥 | AES_KEY_API | 启动时从图片动态提取，保存在本地偏好设置 |

AES_KEY_API 名称中包含 AES，但当前代码只把它作为 URL 防伪 MD5 的输入，未用于 AES 解密。

常量定义位于 hnLibrary/src/main/java/com/hn/library/config/NetConstant.java:300。

## 3. URL 防伪签名

所有通过 NetConstant.setHttpUrl(path) 构造的主接口 URL 都会附加 defenseSign。

### 3.1 计算步骤

设传入接口路径为 path，例如 /user/app/config。

1. 去除路径首尾空白。
2. 计算秒级时间戳，并加上本地保存的时间偏移量。

        urlTime = floor(currentTimeMillis / 1000) + TIMEOFFSET

3. 生成 16 位随机字母数字字符串。
4. 将随机字符串转成小写。
5. 拼接 MD5 原文。

        source = "/v2" + path + "@" + urlTime + "@" + random + "@" + AES_KEY_API

6. 计算小写十六进制 MD5。

        hash = md5HexLower(source)

7. 拼接最终字段。

        defenseSign = urlTime + "-" + random + "-" + hash

8. 拼接最终 URL。

        requestUrl = apiUrl + "/v2" + path + "?defenseSign=" + defenseSign

### 3.2 伪代码

        function buildUrl(path):
            path = trim(path)
            urlTime = floor(now / 1000) + TIMEOFFSET
            random = randomAlphaNumeric(16).lowercase()
            source = "/v2" + path + "@" + urlTime + "@" + random + "@" + AES_KEY_API
            hash = md5HexLower(source)
            defenseSign = str(urlTime) + "-" + random + "-" + hash
            return API_URL + "/v2" + path + "?defenseSign=" + defenseSign

getRadomString() 使用字符集 A-Z a-z 0-9 生成 16 位随机值。代码使用 java.util.Random，随后在 URL 构造处调用 toLowerCase()。MD5 使用 EncryptUtils.md5Encryp()，输出为小写十六进制。

实现位置如下。

- hnLibrary/src/main/java/com/hn/library/config/NetConstant.java:216
- hnLibrary/src/main/java/com/hn/library/utils/EncryptUtils.java:910
- hnLibrary/src/main/java/com/hn/library/utils/EncryptUtils.java:922

### 3.3 时间偏移量

TIMEOFFSET 来自启动阶段访问 https://www.baidu.com 的响应时间。客户端用服务端时间减去本机时间得到偏移量，并保存到本地。

URL 防伪签名使用了 TIMEOFFSET。公共参数中的 timestamp 和 sign 使用 JsonCallback.onStart() 内部直接读取的本机秒级时间，没有叠加 TIMEOFFSET。

## 4. 公共请求参数

所有通过 JsonCallback 执行的请求会追加以下参数。

| 参数 | 值 |
| --- | --- |
| access_token | 本地保存的用户 Token，没有登录时为空字符串 |
| sign | MD5(access_token + "_" + timestamp + "_" + MD5_KEY) |
| timestamp | floor(currentTimeMillis / 1000) |
| public_imei | 设备 IMEI，没有权限或数据时为空 |
| public_app_os | Android |
| public_app_flg | HnBaseApplication.APP_NAME，当前为 wanyouchat |
| public_app_version | 当前 App 版本名 |
| public_app_version_code | 当前 App 版本号 |
| public_device_id | App 生成并保存的设备唯一 ID |
| public_app_channel | 可选，来自 OpenInstall 或 App 元数据 |
| public_oaid | 本地保存的 OAID |

### 4.1 公共参数签名

        timestamp = floor(currentTimeMillis / 1000)
        signSource = access_token + "_" + timestamp + "_" + MD5_KEY
        sign = md5HexLower(signSource)

签名不包含业务参数，也没有参数排序和 JSON 序列化步骤。

### 4.2 请求头

当 NetConstant.SERVER_IS_TEST 为 false 时，客户端增加以下请求头。

        ENCODE: gz

服务端如果根据该请求头返回压缩内容，客户端在响应解析阶段使用 Java Inflater 尝试解压。

公共参数代码位于 hnLibrary/src/main/java/com/hn/library/okgocallback/JsonCallback.java:90。

## 5. 密码字段 AES 加密

密码字段由业务代码显式调用 AESCBCUtil.encryptPwd()，不会由网络层自动扫描或自动加密。

### 5.1 算法参数

| 项目 | 值 |
| --- | --- |
| 算法 | AES |
| 模式 | CBC |
| 填充 | PKCS7 |
| 密钥 | AES_KEY_PWD |
| IV | AES_IV_PWD |
| 输入字符集 | 加密代码使用 String.getBytes()，Android 默认通常为 UTF-8 |
| 输出格式 | Android Base64 默认格式，带填充 |

协议表达如下。

        cipherText = Base64Default(
            AES_CBC_PKCS7_Encrypt(
                plaintextBytes,
                key = "12e2a553b9f5c3bb",
                iv = "a9144c9a0f920867"
            )
        )

### 5.2 已确认的密码字段

当前调用点包括以下字段。

- 登录密码 password
- 设置密码 new_password
- 修改密码 old_password
- 修改密码 new_password
- 重置密码 new_password

调用示例位于以下文件。

- app/src/main/java/com/yuyin/live/biz/HnLoginBiz.java:457
- app/src/main/java/com/yuyin/live/biz/HnUserBiz.java:180

### 5.3 兼容实现示例

        function encryptPassword(password):
            key = UTF8("12e2a553b9f5c3bb")
            iv = UTF8("a9144c9a0f920867")
            encrypted = AES_CBC_PKCS7_Encrypt(UTF8(password), key, iv)
            return Base64_Default_Encode(encrypted)

AESCBCUtil.java 的注释写成了十六进制输出，但实际代码使用的是 Android Base64。兼容实现应按 Base64 处理。

## 6. 响应解密和解压

对于普通 Java Bean 类型，客户端在 JsonConvert.parseClass() 中按以下顺序处理响应。

### 6.1 处理流程

设 HTTP 响应原文为 rawBody。

1. 读取响应字符串。
2. 使用普通接口 AES 密钥尝试 AES-CBC 解密。

        decrypted = AES_CBC_PKCS7_Decrypt(
            Base64_Default_Decode(rawBody),
            key = "jLPxjtrryxNMF3fP",
            iv = "aI0noh23QBCVYk0T"
        )

3. 如果解密失败或结果为空，使用 rawBody 作为候选内容。
4. 对候选内容执行 URL Decode，字符集使用 ISO-8859-1。
5. 使用 Inflater 尝试解压。
6. 解压成功时，把解压结果作为 JSON。
7. 解压失败时，把候选内容本身作为 JSON。
8. 使用 Gson 转换成目标 Java Bean。

伪代码如下。

        function decodeResponse(rawBody):
            decrypted = tryAesCbcDecrypt(
                Base64_Default_Decode(rawBody),
                key = "jLPxjtrryxNMF3fP",
                iv = "aI0noh23QBCVYk0T"
            )

            candidate = decrypted if decrypted is not empty else rawBody

            try:
                encodedBytes = URLDecode(candidate, charset = "ISO-8859-1")
                jsonText = Inflater_Zlib_Decompress(
                    bytes(encodedBytes, "ISO-8859-1")
                )
                if jsonText is not empty:
                    return jsonText
            catch:
                pass

            return candidate

普通接口响应 AES 参数如下。

| 项目 | 值 |
| --- | --- |
| 算法 | AES |
| 模式 | CBC |
| 填充 | PKCS7 |
| 密钥 | AES_KEY |
| IV | AES_IV |
| 输入 | Base64 字符串 |
| 解密输出 | UTF-8 JSON 或压缩内容 |

核心代码位于 hnLibrary/src/main/java/com/hn/library/okgocallback/JsonConvert.java:108 和 hnLibrary/src/main/java/com/hn/library/utils/AESCBCUtil.java:75。

### 6.2 响应类型边界

以下类型会直接读取响应，不经过上述 AES 和压缩流程。

- String
- JSONObject
- JSONArray

当回调使用参数化类型时，JsonConvert.parseParameterizedType() 直接通过 JsonReader 解析，也不会走普通 Java Bean 的 AES 和解压流程。另一个 App 如果需要兼容这类接口，应根据服务端实际返回格式单独处理。

## 7. 动态提取 AES_KEY_API

AES_KEY_API 不直接写在 NetConstant 中。启动时客户端从 ess.png 的 Base64 内容中提取。

图片地址由 NetConstant.essKey 组成。当前逻辑在 HnSplashActivity 和 CommonUtil 中各有一份。

### 7.1 提取步骤

1. 读取图片字节并转成 Base64。
2. 删除字符 +、/、=。
3. 从清洗后的字符串中删除所有非数字字符。
4. 取剩余数字的前 16 位，得到索引描述串。
5. 按以下区间解析 6 个十进制索引。

        index1 = int(digits[0:2])
        index2 = int(digits[2:4])
        index3 = int(digits[4:7])
        index4 = int(digits[7:10])
        index5 = int(digits[10:13])
        index6 = int(digits[13:16])

6. 从清洗后的 Base64 字符串中按以下长度取值。

        part1 = clean[index1 : index1 + 2]
        part2 = clean[index2 : index2 + 2]
        part3 = clean[index3 : index3 + 3]
        part4 = clean[index4 : index4 + 3]
        part5 = clean[index5 : index5 + 3]
        part6 = clean[index6 : index6 + 3]

7. 拼接 6 段结果。

        AES_KEY_API = part1 + part2 + part3 + part4 + part5 + part6

注意，getFirst16Chars() 的实际行为是取前 16 个数字，不是取清洗后字符串的前 16 个原始字符。

相关代码位置如下。

- app/src/main/java/com/yuyin/live/HnSplashActivity.java:258
- app/src/main/java/com/yuyin/live/utils/CommonUtil.java:65
- picturelib/src/main/java/com/luck/picture/lib/utils/BitmapUtils.java:233

## 8. 可直接移植的完整流程

### 8.1 发起请求

        path = "/user/app/config"

        urlTime = floor(now / 1000) + TIMEOFFSET
        random = randomAlphaNumeric(16).lowercase()
        defenseHash = md5HexLower(
            "/v2" + path + "@" + urlTime + "@" + random + "@" + AES_KEY_API
        )

        requestUrl = API_URL + "/v2" + path
            + "?defenseSign=" + urlTime
            + "-" + random
            + "-" + defenseHash

        accessToken = savedTokenOrEmpty()
        bodyTime = floor(now / 1000)

        params = {
            "access_token": accessToken,
            "sign": md5HexLower(
                accessToken + "_" + bodyTime + "_" + MD5_KEY
            ),
            "timestamp": bodyTime,
            "public_imei": imeiOrEmpty(),
            "public_app_os": "Android",
            "public_app_flg": "wanyouchat",
            "public_app_version": appVersionName,
            "public_app_version_code": appVersionCode,
            "public_device_id": deviceId,
            "public_oaid": oaidOrEmpty()
        }

        // 业务参数按接口定义追加
        // 密码字段先调用 encryptPassword()
        // 通过表单或 multipart 发送

### 8.2 解析响应

        rawBody = httpResponse.bodyAsString()
        jsonText = decodeResponse(rawBody)
        model = parseJson(jsonText)

## 9. 其他加密工具的范围

EncryptUtils 还提供 MD2、MD5、SHA、HMAC、DES、3DES 和 AES-ECB-NoPadding 等通用方法。当前主接口链路实际确认使用的是以下方法。

- md5Encryp() 用于公共参数签名和 URL 防伪签名
- getDefenseHash() 组装 URL 防伪签名的 MD5 原文
- getRadomString() 生成 URL 防伪签名随机串
- AESCBCUtil.encryptPwd() 加密密码
- AESCBCUtil.decrypt() 解密普通接口响应

AESECBUtil、CipherUtils 以及 EncryptUtils 中的 DES、3DES、AES-ECB 通用方法没有发现被主 API 请求链路调用。

## 10. 外围接口说明

### 10.1 埋点接口

HnTracking.kt 中保留了一套埋点签名代码。

        signValue = md5HexLower(timestamp + "_" + APP_KEY)

对应请求头设计如下。

        public-app-id
        sign-timestamp
        sign-value

当前上传请求代码处于注释状态，onPageStart() 和 onPageEnd() 当前主要执行日志输出。它不属于主业务 API 的 JsonCallback 签名链路。

### 10.2 NetGuard

NetGuardInitializer 负责初始化第三方 Shield SDK。当前源码中没有看到它对 OkGo 请求体、响应体或签名字段进行加解密转换。NetworkDefenseGate 也没有发现被主请求链路调用。

## 11. 兼容性注意事项

1. MD5 输出必须使用小写十六进制。
2. URL 防伪签名的原文分隔符是 @，最终字段分隔符是 -。
3. URL 防伪签名使用带 TIMEOFFSET 的时间，公共参数签名使用未加偏移的本机时间。
4. AES_KEY_API 用于 URL 防伪 MD5，不要拿它作为响应 AES 密钥。
5. 密码和响应使用不同的 AES 密钥和 IV。
6. AES 输出和响应输入都是 Base64，代码注释中的“十六进制”与实际实现不一致。
7. 响应解压按 Inflater 处理，兼容端应优先使用 zlib 解压实现。
8. String、JSONObject、JSONArray 和部分参数化类型的解析路径会绕过普通 Java Bean 的解密逻辑。
9. 业务层使用 .params() 传输普通参数，部分接口使用 multipart。接口调用方需要保持原接口的提交格式。

## 12. 源码索引

- hnLibrary/src/main/java/com/hn/library/config/NetConstant.java
- hnLibrary/src/main/java/com/hn/library/okgocallback/JsonCallback.java
- hnLibrary/src/main/java/com/hn/library/okgocallback/JsonConvert.java
- hnLibrary/src/main/java/com/hn/library/utils/AESCBCUtil.java
- hnLibrary/src/main/java/com/hn/library/utils/EncryptUtils.java
- app/src/main/java/com/yuyin/live/HnSplashActivity.java
- app/src/main/java/com/yuyin/live/utils/CommonUtil.java
- picturelib/src/main/java/com/luck/picture/lib/utils/BitmapUtils.java

