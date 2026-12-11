# 装扮新版功能 iOS 对接：彩色昵称、关系加速卡、房间热度值卡

> 对齐依据：Android 当前实现（2026-09-22）。下文路径含统一 `/v2` 前缀；域名、鉴权及 `defenseSign` 继续使用 iOS 现有网络层。示例 JSON 只展示相关字段，字段值仅用于说明，并非真实接口响应。

## 1. 功能入口与公共规则

装扮商城、我的装扮各新增三个分类，商城购买后的卡片在“我的装扮”使用；彩色昵称属于佩戴型装扮，在“我的装扮”选择使用或恢复默认。

| 分类 | `category` | 商城交互 | 我的装扮交互 |
| --- | --- | --- | --- |
| 彩色昵称 | `user_colorful` | 点击商品预览自己的昵称效果，选择商品购买 | 点击“使用”佩戴；支持恢复默认 |
| 关系加速卡 | `user_intimacy` | 选择商品购买 | 点击“使用”选择关系、数量，确认消耗 |
| 房间热度值卡 | `room_hot` | 选择商品购买 | 点击“使用”输入房间号、数量，确认消耗 |

三个分类沿用已有的商品卡片、底部价格及购买流程。商品静态图为 `ornament_static_img`，名称为 `ornament_name`；购买价格/类型由服务端字段决定，不要把卡片使用数量与商城购买数量混为一谈。

### 公共接口

| 场景 | 方法与地址 | 请求参数 | 主要返回字段/说明 |
| --- | --- | --- | --- |
| 商城商品列表 | `POST /v2/ornament/ornament/list` | `category`、`page`（从 1 开始）、`pagesize=20`、`all_buy_category=Y`、`buy_category=coin`（积分商城上下文为 `score`） | `d.list[]` 商品；价格、购买类型和外观字段见下文 |
| 我的装扮列表 | `POST /v2/ornament/ornament/ownerList` | `category`、`page`（从 1 开始）、`pagesize=20` | `d.list[]` 已拥有装扮及 `d.user_colorful_nickname`（彩色昵称当前佩戴项） |
| 我的装扮概况 | `POST /v2/ornament/ornament/owner` | 无新增参数 | `d.user_colorful_nickname` 当前生效颜色配置 |
| 购买商品 | `POST /v2/ornament/ornament/buy` | `ornament_id` | 成功后提示购买成功；服务器结算价格并可能返回新的余额 |

以上 POST 在 Android 中以表单参数（multipart）发送。请求商品列表按对应分类传 `category`，分页达到末页后停止加载；列表空时显示现有空状态。购买前 Android 会检查是否游客及当前余额：游客引导绑定手机，积分/金币不足分别走现有引导；最终能否购买仍以服务端响应为准。商城商品字段包括 `ornament_id`、`ornament_category`、`ornament_name`、`ornament_static_img`、`ornament_buy_category`（`coin` / `score` 等）、`ornament_sale_coin`、`ornament_sale_score`、`ornament_effective_day`、`ornament_attributes`。`ornament_effective_day=-1` 显示“永久”，其他值按天数展示；`ornament_buy_category` 为活动类时沿用原有活动链接规则。

爱榜 `POST /v2/live/rank/loveRankingList2` 和幸运榜 `POST /v2/live/rank/luckRankingList` 的用户/列表项新增 `user_ornament_id`，请按字符串解码并保留；它表示用户持有的装扮实例 ID，与商品定义 ID `ornament_id` 不同。

**路径注意**：Android 另定义了 `POST /v2/ornament/ornament/listV2`（仅传 `category`），但上述三个商城分类的实际页面目前调用的是带分页参数的 `list`。不要因为方法名为“新版”就误用 `listV2`。

### 我的装扮卡片列表

`ownerList.d.list[]` 中通过 `ornament_id` 识别商品，通过 `user_ornament_id` 识别当前用户持有的装扮实例；使用两种消耗卡时必须传 `user_ornament_id`。`show_time` 为当前有效期文案，`expire_flg=Y` 表示过期，过期项不可点击使用。仅在两种消耗卡的名称下展示 `user_ornament_attributes.amount` + `张`；该属性或数量缺失时 Android 显示 `0张`。彩色昵称不展示张数。两种卡片**不是佩戴状态**，使用成功后重拉当前分类的 `ownerList` 更新张数，不应切换成“使用中”。

卡片分类的 `ownerList` 响应片段示意：

```json
{
  "d": {
    "list": [
      {
        "ornament_id": "501",
        "user_ornament_id": "9001",
        "ornament_name": "关系加速卡",
        "ornament_category": "user_intimacy",
        "show_time": "永久",
        "expire_flg": "N",
        "user_ornament_attributes": { "amount": 3 }
      }
    ]
  }
}
```

`amount` 在 Android 模型中按字符串接收；iOS 解码时建议兼容数字或数字字符串。

卡片数量默认 `1`，两种弹窗均支持 `-`、`+` 和直接输入整数；最小有效数量为 `1`，减号在 `1` 停止；UI 不设置人为最大张数。提交前校验为正整数，非法或空值提示“请输入正确的使用数量”。实际可用库存与接口 `number` 的服务端整数取值限制由服务端校验，失败时保留弹窗并展示错误，不应在客户端默默截断数量。数量输入区域为圆角胶囊背景。

## 2. 彩色昵称

### 对接接口与数据结构

| 场景 | 方法与地址 | 关键参数/字段 |
| --- | --- | --- |
| 商城预览 | `POST /v2/ornament/ornament/list` | `category=user_colorful`；当前商品 `ornament_attributes` 是颜色配置对象 |
| 查询拥有及当前佩戴 | `POST /v2/ornament/ornament/ownerList` | `category=user_colorful`；`d.user_colorful_nickname.ornament_id` 为当前佩戴 ID，颜色配置优先取该对象的 `user_ornament_attributes`，缺失时取 `ornament_attributes` |
| 佩戴 | `POST /v2/user/profile/update` | `user_colorful_nickname=<ornament_id>` |
| 恢复默认 | `POST /v2/user/profile/update` | `user_colorful_nickname=0` |

商品与用户颜色配置均为 **JSON 对象**，不是 JSON 字符串。配置形如：

```json
{
  "type": "gradient",
  "direction": "left_to_right",
  "color": ["#FF5B8D", "#7A5CFF"]
}
```

- `type=solid`：使用第一个有效颜色；`type=gradient`：按数组顺序等距渐变；有效颜色只有一个时按纯色处理，最多使用前 8 个有效颜色。
- `direction` 支持 `left_to_right`、`right_to_left`、`top_to_bottom`、`bottom_to_top`；未识别时按从左到右处理。
- 商城点击商品时，使用**所点击商品**的 `ornament_attributes` 和当前用户昵称进行预览，不使用当前已佩戴颜色。
- 个人昵称显示读取对应用户数据中的 `user_colorful_nickname` 配置，仅给昵称文字着色，不给整句文案/其他用户的昵称着色；配置为空或颜色均无效时恢复原默认文本颜色。个人资料、列表、房间、聊天和消息等昵称显示需统一处理，特别注意异步刷新及列表复用清除旧样式。
- 我的装扮以当前佩戴 `ornament_id` 判断“使用中”；Android 另外通过颜色配置一致性兜底。佩戴/恢复默认成功后更新本地用户信息与列表状态，失败则不改变展示。在**本次新增的三个分类中**，“恢复默认”仅对彩色昵称有意义，两种卡片不应走佩戴清空接口。

更完整的颜色协议、渲染实现建议与边界用例见 [彩色昵称 iOS 对接文档](colorful_nickname_ios_integration.md)。

## 3. 关系加速卡

### 接口

| 顺序 | 方法与地址 | 请求/返回 |
| --- | --- | --- |
| 1. 查询可加速关系 | `GET /v2/ornament/ornament/intimacyAccelerationList` | 无新增业务参数；读取 `d.list[]` |
| 2. 确认使用 | `POST /v2/ornament/ornament/useIntimacyAcceleration` | `user_ornament_id`（当前用户持有的卡片实例 ID）、`intimacy_id`（所选关系 ID）、`number`（正整数，默认 1） |

关系列表的一条数据示意（字段均以实际响应为准）：

```json
{
  "d": {
    "list": [
      {
        "user_intimacy_id": "301",
        "user_id": "1001",
        "to_user_id": "1002",
        "user_nickname": "甲",
        "to_user_nickname": "乙",
        "user_avatar": "https://example.com/a.png",
        "to_user_avatar": "https://example.com/b.png",
        "level_icon": "https://example.com/level.png",
        "relation_expire_time": 1793435070,
        "acceleration_ratio": "0",
        "acceleration_expire_time": 0
      }
    ]
  }
}
```

提交时 `intimacy_id` 优先取列表项 `user_intimacy_id`，兼容旧字段 `intimacy_id`，**不要传用户 ID**。`user_id` / `to_user_id`（兼容 `user_intimacy_user_id` / `user_intimacy_to_user_id`）用来判断左右顺序：如果 `to_user_id` 是当前用户，左侧显示 `to_user_avatar`、`to_user_nickname`，右侧显示 `user_avatar`、`user_nickname`；如果 `user_id` 是当前用户则相反，始终本人在左。旧数据缺少这两个 ID 时 Android 回退 `my_user_*` 做本人侧展示。中间关系等级图**加载 `level_icon` 图片**，无图片时隐藏，不用文字代替。

### 弹窗、时间与异常状态

1. 点击“我的装扮”内的关系加速卡“使用”，弹出“请选择要加速的关系”并请求列表；默认选中第一条，可切换关系。选中背景为 `#1A8C59FF`、`1dp #998C59FF` 描边、`8dp` 圆角。
2. 一条关系显示一条高度，两条显示两条高度；超过两条时容器固定为 **2.5 条**，余下列表可滑动。Android 单条布局高 `88dp`。`d.list` 为空时显示插画和“暂无可加速的关系”，隐藏数量控件及确认按钮；查询失败显示“关系列表加载失败”并提示错误。
3. “关系剩余”优先用 `relation_expire_time`（Unix **秒**）减客户端当前 Unix 秒，按**天、时、分**显示，舍弃不足一分钟的秒；天数为零不显示天，天/小时均为零仅显示分，剩余不大于零显示“已到期”。时间字段缺失时可回退 `build_duration`，均缺失显示 `--`。关系到期时间**不是**加速卡的剩余时间。
4. `acceleration_ratio=0`（包括 `"0"`、`"0.0"`）表示未加速，状态文案及前置图标整组隐藏。已加速时优先取 `acceleration_expire_time` 计算剩余天/时/分并展示“加速中 …”，已到期隐藏；若该到期时间缺失，Android 兼容 `acceleration_duration` 等时长字段。界面重进时重新根据当前时间计算。
5. 数量按公共规则校验后，确认传 `user_ornament_id`、`intimacy_id`、`number`；`user_ornament_id` 来自当前 `ownerList.d.list[]` 卡片项，不能用商品定义 ID `ornament_id` 替代。提交期间禁用重复确认。成功提示接口消息（无消息则“使用成功”）、关闭弹窗、刷新 `ownerList`；失败保留选择、恢复按钮并提示错误。

## 4. 房间热度值卡

### 接口

| 顺序 | 方法与地址 | 请求/返回 |
| --- | --- | --- |
| 1. 查询房间 | `POST /v2/live/room/searchRoom` | `keyword=<用户输入的房间号>`；`d.list` 非空取第一条的 `room_name` 展示到房间名称处 |
| 2. 确认使用 | `POST /v2/ornament/ornament/useRoomHotBoost` | `user_ornament_id`（当前用户持有的卡片实例 ID）、`room_number`（输入的房间号）、`number`（正整数，默认 1） |

房间查询示例：输入 `9056` 就传 `keyword=9056`，**不是**字符串 `"[9056]"`；返回示意为 `{"d":{"list":[{"room_id":"109","room_number":"9056","room_name":"星光房间"}]}}`。用户输入的是房间号/房间 ID 界面文案，调用使用接口时传 **`room_number`，不是 `room_id`**；不要把查询结果里的 `room_id` 代入。

### 弹窗和使用流程

1. 点击热度卡“使用”打开底部弹窗“请选择要使用的房间”，填写数字房间号。输入变化立即清空旧房间名称，停止输入约 `500ms` 后查询；键盘完成或输入框失焦也可触发查询。只采用与**当前输入**匹配的查询响应，防止连续输入时过期响应覆盖名称。
2. 查询结果 `d.list` 非空时取第一条 `room_name` 显示；为空提示“未找到该房间”，不允许盲目提交。房间查询失败提示错误并保留输入。用户在查询完成前点击确认时，先完成查询，查到房间再自动继续使用。
3. 数量按公共规则填写或加减。点击“确认”且房间已查到后，POST `user_ornament_id`、原输入的 `room_number`、`number`；`user_ornament_id` 来自当前 `ownerList.d.list[]` 卡片项，不能用商品定义 ID `ornament_id` 替代。提交中禁重复点击。成功提示“使用成功”、关闭弹窗、刷新 `ownerList`；失败保留弹窗和数据，恢复按钮并提示服务端错误。

## 5. iOS 联调检查

- [ ] 商城与我的装扮三个分类正确传 `category`；商城用当前分页 `list`，我的装扮用 `ownerList`，购买用 `buy`。
- [ ] 两种卡片展示服务端库存 `amount张`；选择数量可输入正整数，服务端库存/数值限制错误完整提示，成功刷新列表。
- [ ] 彩色昵称商品预览与当前佩戴数据分开；佩戴/恢复默认更新缓存，普通昵称、渐变及单元格复用正确。
- [ ] 关系列表空、失败、超过两条、本人左右互换、`level_icon`、两种到期时间和 `acceleration_ratio=0` 均覆盖。
- [ ] 房间号输入变化不会保留旧名称；`keyword=9056` 查到首条名称后使用接口传 `room_number=9056`，空结果/失败均不消耗卡片。
