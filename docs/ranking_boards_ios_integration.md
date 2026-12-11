# 首页榜单与房间榜单 iOS 对接文档

> 对齐依据：Android 当前实现（2026-09-23）。本文只覆盖本版本首页榜单、房间榜单新增和调整内容。接口路径已包含统一的 `/v2` 前缀；域名、登录态、公共请求头、`defenseSign` 和错误码处理沿用 iOS 现有网络层。

## 1. 产品范围

### 1.1 首页榜单

首页榜单入口打开排行榜页面，顶部有四个一级页签：

| 页签 | `room_id` | 说明 |
| --- | --- | --- |
| 魅力榜 | `0` | 全站用户魅力榜 |
| 财富榜 | `0` | 全站用户财富榜 |
| 真爱榜 | `0` | 全站礼物关系榜，包含浅遇、倾心、挚爱三个等级 |
| 幸运榜 | `0` | 全站幸运礼物记录榜 |

首页的 `room_id` 固定传字符串 `"0"`，不要传空字符串或当前房间 ID。

### 1.2 房间榜单

从直播间进入房间榜单时传当前房间 ID。房间 ID 不为 `0` 时展示：

| 页签 | 说明 |
| --- | --- |
| 魅力榜 | 当前房间的魅力贡献 |
| 贡献榜 | 当前房间的财富/金币贡献 |
| 真爱榜 | 当前房间的礼物关系榜，包含浅遇、倾心、挚爱三个等级 |
| 守护榜 | 当前房间的守护关系榜 |

当 `room_id=0` 打开房间榜容器时，当前 Android 只展示魅力榜和贡献榜；守护榜、真爱榜属于具体房间场景。幸运榜目前只挂在首页榜单入口，房间榜入口没有幸运榜页。

## 2. 交互规则

### 2.1 魅力榜和财富/贡献榜

- 首页和房间榜均支持时间页签：今日、昨日、本周。
- 具体房间额外支持上周。
- 时间页签对应接口的 `category`：`day`、`yesterday`、`week`、`lastweek`。
- 返回列表前 3 名作为顶部前三展示，其余从第 4 名开始显示列表序号。
- 点击用户头像或列表项进入用户主页。
- `user_rank_show_flg="N"` 时不允许进入用户主页。
- 当前版本这两类接口返回完整榜单，不使用 `page/pagesize` 上拉分页。

### 2.2 真爱榜

真爱榜内部有三个等级页签：

| UI 文案 | `level` |
| --- | --- |
| 浅遇 | `lv1` |
| 倾心 | `lv2` |
| 挚爱 | `lv3` |

日期选择：

- `day=0`：今日
- `day=1`：昨日

交互要求：

- 等级页签和日期组合唯一确定一份数据，建议 iOS 按 `(room_id, day, level)` 缓存或独立维护分页状态。
- 切换等级或日期时，从第 1 页重新请求，清空当前组合的旧列表，不能把不同等级/日期的数据拼接在一起。
- 列表支持下拉刷新和上拉加载更多，每页默认 20 条。
- 点击左侧用户或右侧用户头像进入对应用户主页；`user_rank_show_flg="N"` 时禁用对应点击。
- 列表展示送礼双方头像、昵称、礼物图标和送礼时间。昵称需要支持 `user_colorful_nickname` 彩色昵称对象。

### 2.3 幸运榜

幸运榜使用与真爱榜相同风格的分段切换控件，只有两个选项：

- 今日：`day=0`
- 昨日：`day=1`

交互要求：

- 首次进入默认选择今日。
- 切换日期立即刷新列表，从第 1 页重新请求并清空旧日期数据。
- 支持下拉刷新和上拉加载更多，每页默认 20 条。
- 列表项展示用户头像、用户昵称、礼物图标和礼物记录时间。
- 点击列表项进入 `get_user` 对应的用户主页；没有可用用户 ID 时不执行跳转。
- 没有数据时显示空状态；分页请求失败时保留已有列表并允许重试。

## 3. 公共请求约定

- HTTP 方法：`POST`
- Android 使用 multipart/form-data 形式提交表单参数；iOS 可使用现有表单 POST 封装。
- 所有路径均为 `https://{api-host}/v2` + 下表路径。
- `room_id`、`day`、`page`、`pagesize`、`level`、`category` 建议按字符串传输，服务端当前可兼容数字字符串。
- 通用响应外层：

```json
{
  "c": 0,
  "m": "请求成功",
  "d": {},
  "t": "服务器时间",
  "traceId": "请求链路 ID"
}
```

`c=0` 表示请求成功；业务失败时以 `c` 和 `m` 为准，不要只依据 HTTP 状态码判断。

## 4. 接口清单

### 4.1 魅力榜

`POST /v2/live/rank/getCoin`

请求参数：

| 参数 | 类型 | 首页 | 房间榜 | 说明 |
| --- | --- | --- | --- | --- |
| `room_id` | String | `"0"` | 当前房间 ID | 首页总榜传 `0` |
| `category` | String | `day/yesterday/week` | `day/yesterday/week/lastweek` | 时间范围 |

### 4.2 财富/贡献榜

`POST /v2/live/rank/rich`

请求参数与魅力榜相同：`room_id`、`category`。区别仅为接口地址和榜单含义。

魅力榜和财富榜响应结构：

```json
{
  "c": 0,
  "m": "请求成功",
  "d": {
    "rank": [
      {
        "user_id": "100001",
        "user_nickname": "用户昵称",
        "user_avatar": "https://...",
        "user_avatar_frame": "0",
        "user_rank_show_flg": "Y",
        "rank_score": 12345,
        "user_colorful_nickname": {}
      }
    ],
    "my_index": "1"
  }
}
```

`d.rank` 的顺序就是榜单顺序。`rank_score` 为当前榜单分值，iOS 应使用服务端返回值，不自行计算。

### 4.3 真爱榜

`POST /v2/live/rank/loveRankingList2`

请求参数：

| 参数 | 类型 | 必填 | 取值 |
| --- | --- | --- | --- |
| `room_id` | String | 是 | 首页传 `0`，房间榜传当前房间 ID |
| `day` | String | 是 | `0` 今日，`1` 昨日 |
| `level` | String | 是 | `lv1` 浅遇，`lv2` 倾心，`lv3` 挚爱 |
| `page` | Int/String | 是 | 从 `1` 开始 |
| `pagesize` | Int/String | 是 | 默认 `20` |

响应结构：

```json
{
  "c": 0,
  "m": "请求成功",
  "d": {
    "rows": [
      {
        "gift_log_user_id": "100001",
        "gift_log_get_user_id": "100002",
        "gift_log_gift_name": "礼物名称",
        "gift_log_gift_logo": "https://...",
        "gift_log_gift_total_coin": "100",
        "gift_log_create_time": "1790051170",
        "gift_log_create_time_text": "2026-09-22 12:26:10",
        "user": {
          "user_id": "100001",
          "user_nickname": "送礼用户",
          "user_avatar": "https://...",
          "user_rank_show_flg": "Y",
          "user_gender": "male",
          "user_colorful_nickname": {}
        },
        "get_user": {
          "user_id": "100002",
          "user_nickname": "收礼用户",
          "user_avatar": "https://...",
          "user_rank_show_flg": "Y",
          "user_gender": "female",
          "user_colorful_nickname": {}
        }
      }
    ],
    "page": 1,
    "pagesize": 20,
    "pagetotal": 3,
    "total": 42,
    "prev": 1,
    "next": 2
  }
}
```

字段说明：

- `user` 是送礼方，`get_user` 是收礼方。
- `gift_log_create_time` 是 Unix 秒级时间戳，优先展示 `gift_log_create_time_text`。
- `gift_log_gift_logo` 是礼物图标地址，`gift_log_gift_name` 是礼物名称。
- `gift_log_gift_total_coin`、`gift_log_gift_coin`、`gift_log_gift_number` 等金额/数量字段当前以字符串返回，展示或计算前按业务需要转换为 Decimal/整数。
- 头像、昵称、用户可见性均以嵌套用户对象为准。

### 4.4 幸运榜

`POST /v2/live/rank/luckRankingList`

请求参数：

| 参数 | 类型 | 必填 | 取值 |
| --- | --- | --- | --- |
| `room_id` | String | 是 | 当前版本首页传 `0` |
| `day` | String | 是 | `0` 今日，`1` 昨日 |
| `page` | Int/String | 是 | 从 `1` 开始 |
| `pagesize` | Int/String | 是 | 默认 `20` |

响应结构：

```json
{
  "c": 0,
  "m": "请求成功",
  "d": {
    "rows": [
      {
        "gift_log_get_user_id": "100021",
        "gift_log_gift_name": "梦境之约",
        "gift_log_gift_logo": "https://...",
        "gift_log_gift_coin": "334400",
        "gift_log_gift_number": "1",
        "gift_log_gift_total_coin": "334400",
        "gift_log_create_time": "1790051170",
        "gift_log_create_time_text": "2026-09-22 12:26:10",
        "get_user": {
          "user_id": "100021",
          "user_nickname": "橙C美式",
          "user_avatar": "https://...",
          "user_avatar_frame": "0",
          "user_rank_show_flg": "Y",
          "user_nobility_level": "6",
          "user_nobility_flg": "Y",
          "user_written_off_flg": "N",
          "user_rich_level": "39",
          "user_charm_level": "40",
          "user_gender": "male",
          "user_nobility_source": "",
          "user_colorful_nickname": {}
        }
      }
    ],
    "page": 1,
    "pagesize": 20,
    "pagetotal": 1,
    "total": 1,
    "prev": 1,
    "next": 1
  }
}
```

幸运榜以 `d.rows` 为列表，用户信息在 `get_user` 中，不要从行对象同级的 `user_nickname`、`user_avatar` 读取。列表项点击使用 `get_user.user_id`。

### 4.5 守护榜

`POST /v2/live/rank/guardRankingList`

请求参数：

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `room_id` | String | 是 | 当前房间 ID |

响应核心结构：`d.rows[]`。每行包含 `rank_score`、`user`、`get_user`，其中 `user` 和 `get_user` 的用户字段与真爱榜的嵌套用户对象基本一致。

当前 Android 房间守护榜交互：第一条记录单独作为顶部守护关系展示，其余记录进入列表；接口调用没有接入上拉分页，iOS 按当前返回结果一次性展示即可。

## 5. 分页和刷新实现建议

适用于真爱榜和幸运榜：

1. 首次请求使用 `page=1`，请求成功后替换列表。
2. 上拉时仅在没有其他请求、且仍有下一页时递增页码。
3. `d.pagetotal > 0` 时用 `page < pagetotal` 判断是否还有更多；没有有效 `pagetotal` 时，用本页条数是否达到 `pagesize` 兜底。
4. 请求成功后追加本页数据；最后一页隐藏加载更多状态。
5. 加载失败时保留已有数据、回退当前页并允许再次触发同一页请求。
6. 下拉刷新、日期切换、真爱等级切换都要重置为 `page=1`，并清理当前筛选条件对应的旧列表。
7. 防止重复请求：日期/等级切换发起首屏请求后，直到响应成功或失败前，不应同时发起上拉请求。

魅力榜、财富榜和守护榜当前没有统一分页参数或分页状态，iOS 不要直接套用真爱榜/幸运榜的分页逻辑。

## 6. iOS 对接检查清单

- [ ] 首页榜单使用 `room_id=0`；房间榜单使用当前房间 ID。
- [ ] 首页一级页签为魅力、财富、真爱、幸运；房间页签根据 `room_id` 展示魅力、贡献、真爱、守护。
- [ ] 魅力/财富时间值正确映射为 `day/yesterday/week/lastweek`。
- [ ] 真爱等级正确映射为 `lv1/lv2/lv3`，日期正确映射为 `0/1`。
- [ ] 真爱榜、幸运榜请求携带 `page` 和 `pagesize=20`，响应读取 `d.rows`。
- [ ] 幸运榜用户信息从 `get_user` 读取，真爱榜分别从 `user` 和 `get_user` 读取。
- [ ] 正确处理 `pagetotal`、空列表、末页和加载失败重试。
- [ ] `user_rank_show_flg="N"` 时不跳转用户主页。
- [ ] 保留并渲染 `user_colorful_nickname` 对象，不能只保留昵称字符串。
- [ ] 金额、数量和时间戳字段按字符串兼容处理，避免直接使用固定 Int 类型解析。
- [ ] 真爱榜、幸运榜切换筛选条件后不会显示上一个条件的缓存数据。
