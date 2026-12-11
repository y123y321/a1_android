# 彩色昵称 iOS 对接文档

> 文档日期：2026-09-20  
> 对齐版本：Android 当前彩色昵称实现

## 1. 功能说明

彩色昵称分为两个使用场景：

1. 装饰商城增加“彩色昵称”分类，用户点击商品时预览该商品的昵称颜色效果。
2. App 所有用户昵称展示位置，在 `user_colorful_nickname` 有有效配置时显示纯色或渐变昵称；没有配置或配置无效时保持原来的普通昵称样式。

商城商品中的 `ornament_attributes` 与用户信息中的 `user_colorful_nickname` 使用完全相同的数据结构。两个字段均为 **JSON 对象**，不是 JSON 字符串。

## 2. 商城接口

### 2.1 请求

- 请求地址：`POST /ornament/ornament/list`
- 彩色昵称分类参数：`category=user_colorful`

Android 当前请求参数如下：

| 参数 | 示例 | 说明 |
| --- | --- | --- |
| `page` | `1` | 页码 |
| `pagesize` | `20` | 每页数量 |
| `category` | `user_colorful` | 彩色昵称分类，必传 |
| `all_buy_category` | `Y` | 获取全部购买类型 |
| `buy_category` | `coin` | 购买类型，沿用商城现有规则 |

### 2.2 返回字段

商城列表项新增/使用以下字段：

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `ornament_category` | `String` | 彩色昵称商品为 `user_colorful` |
| `ornament_attributes` | `Object?` | 当前商品的颜色配置，用于商城预览 |

示例：

```json
{
  "d": {
    "list": [
      {
        "ornament_id": "10001",
        "ornament_name": "蜜桃昵称",
        "ornament_category": "user_colorful",
        "ornament_attributes": {
          "type": "solid",
          "direction": "",
          "color": ["#FF5B8D"]
        }
      }
    ]
  }
}
```

用户点击彩色昵称商品时，使用当前登录用户昵称和该商品的 `ornament_attributes` 展示预览弹窗。此处不要使用用户当前已经佩戴的 `user_colorful_nickname`，否则预览的不是所点击商品。

## 3. 用户接口返回字段

所有返回 `user_nickname` 的接口或消息数据，都需要在同一个用户对象内返回同级字段 `user_colorful_nickname`。

| 字段 | 类型 | 必传 | 说明 |
| --- | --- | --- | --- |
| `user_nickname` | `String` | 是 | 用户昵称文本 |
| `user_colorful_nickname` | `Object?` | 否 | 当前生效的彩色昵称配置；未佩戴时可返回 `null` 或不返回 |

示例：

```json
{
  "user_id": "123456",
  "user_nickname": "小柚子",
  "user_colorful_nickname": {
    "type": "gradient",
    "direction": "left_to_right",
    "color": ["#FF5B8D", "#7A5CFF"]
  }
}
```

注意事项：

- 字段必须与它对应的 `user_nickname` 位于同一个用户对象内。嵌套用户对象，例如 `user`、`fuser`、房主、送礼人、收礼人，也遵循此规则。
- HTTP 接口、IM 消息、Socket 推送、本地中间模型都要透传该对象，不能只传昵称字符串。
- 商城的 `ornament_attributes` 表示待预览商品的效果；`user_colorful_nickname` 表示该用户当前实际生效的效果。

## 4. 颜色配置协议

统一对象结构：

```json
{
  "type": "solid",
  "direction": "",
  "color": ["#FF5B8D"]
}
```

### 4.1 字段定义

| 字段 | 类型 | 取值 | 说明 |
| --- | --- | --- | --- |
| `type` | `String` | `solid` / `gradient` | 纯色或渐变 |
| `direction` | `String` | 见方向表 | 纯色时可传空字符串 |
| `color` | `[String]` | 颜色数组 | 纯色取第一个有效颜色；渐变按数组顺序等距分布 |

颜色值建议后端统一返回大写的 `#RRGGBB`，例如 `#FF5B8D`。当前 Android 兼容 `0xRRGGBB`，但这不应作为新数据的标准格式。单个配置最多使用前 8 个有效颜色。

### 4.2 渐变方向

| `direction` | 效果 |
| --- | --- |
| `left_to_right` | 从左向右渐变 |
| `right_to_left` | 从右向左渐变 |
| `top_to_bottom` | 从上向下渐变 |
| `bottom_to_top` | 从下向上渐变 |

方向为空或无法识别时，Android 默认按 `left_to_right` 处理。

### 4.3 配置示例

纯色：

```json
{
  "type": "solid",
  "direction": "",
  "color": ["#FF5B8D"]
}
```

左右渐变：

```json
{
  "type": "gradient",
  "direction": "left_to_right",
  "color": ["#FF5B8D", "#7A5CFF"]
}
```

右向左渐变：

```json
{
  "type": "gradient",
  "direction": "right_to_left",
  "color": ["#FF5B8D", "#7A5CFF"]
}
```

上下渐变：

```json
{
  "type": "gradient",
  "direction": "top_to_bottom",
  "color": ["#FFCE5C", "#FF5B8D", "#7A5CFF"]
}
```

下向上渐变：

```json
{
  "type": "gradient",
  "direction": "bottom_to_top",
  "color": ["#FFCE5C", "#7A5CFF"]
}
```

## 5. Android 当前展示规则

Android 已封装统一入口 `HnColorfulNicknameUtil`，主要能力如下：

| 方法能力 | 使用场景 |
| --- | --- |
| 设置完整昵称 | `TextView` 内容只有昵称 |
| 构建完整昵称文本 | Adapter 或其他需要返回富文本的场景 |
| 设置整段文本中的昵称 | 例如“某某的直播间”或系统提示 |
| 按明确范围设置昵称 | 一段文字中有多个昵称或昵称重复时 |

解析和渲染规则：

1. 昵称为空时显示空文本，不崩溃。
2. 配置为 `null`、空对象、颜色数组为空或颜色全部非法时，显示普通昵称，沿用控件原文本颜色。
3. `type=solid` 时只使用第一个有效颜色。
4. 只有一个有效颜色时，即使 `type=gradient` 也按纯色显示。
5. 渐变颜色按照 `color` 数组顺序等距分布，超出 8 个只取前 8 个有效颜色。
6. 渐变范围只覆盖昵称本身，不覆盖前缀、后缀、等级、提示语或消息正文。
7. 一段文本中昵称可能重复时，调用方需要提供明确的昵称范围，不能只通过字符串搜索定位。

当前已经覆盖个人中心、用户主页、用户列表、排行榜、搜索、聊天室、公屏、麦位、IM、红包、关系、社区、跑马灯、Toast 和弹窗等昵称展示场景。

## 6. iOS 数据模型建议

```swift
struct ColorfulNicknameConfig: Decodable {
    let type: String?
    let direction: String?
    let color: [String]?
}

struct UserDTO: Decodable {
    let userNickname: String
    let userColorfulNickname: ColorfulNicknameConfig?

    enum CodingKeys: String, CodingKey {
        case userNickname = "user_nickname"
        case userColorfulNickname = "user_colorful_nickname"
    }
}

struct OrnamentDTO: Decodable {
    let ornamentCategory: String?
    let ornamentAttributes: ColorfulNicknameConfig?

    enum CodingKeys: String, CodingKey {
        case ornamentCategory = "ornament_category"
        case ornamentAttributes = "ornament_attributes"
    }
}
```

不要把 `user_colorful_nickname` 或 `ornament_attributes` 定义成 `String` 后再做第二次 JSON 解析。

## 7. iOS 公共展示组件建议

iOS 建议也只保留一个公共入口，例如 `ColorfulNicknameRenderer`，业务页面不得自行解析配置。建议至少提供：

```swift
func applyNickname(
    _ nickname: String?,
    config: ColorfulNicknameConfig?,
    to label: UILabel
)

func applyNickname(
    in fullText: String,
    nicknameRange: NSRange,
    config: ColorfulNicknameConfig?,
    to label: UILabel
)
```

实现要点：

- 纯色可以通过 `NSAttributedString.Key.foregroundColor` 设置完整昵称或指定范围。
- 渐变不能只设置 `UILabel.textColor`。可使用 `CAGradientLayer + 文字 mask`，或者基于 Core Text 自定义绘制。
- 渐变的起止点必须基于昵称实际绘制区域，而不是整个屏幕。整段文本中只渲染昵称范围。
- Label 完成布局后再计算渐变区域；控件尺寸、文字、字号、行数变化，以及 Cell 复用时都要重新刷新渐变和 mask。
- 多行昵称需要以最终文字布局结果为准，不能只用字符串长度估算宽高。
- 颜色解析失败时忽略该颜色；最终没有有效颜色时清理旧渐变层并恢复普通昵称样式，避免列表复用残留。
- `direction` 建议映射为：左右 `(0, 0.5) -> (1, 0.5)`、右左反向、上下 `(0.5, 0) -> (0.5, 1)`、下上反向。

中间展示模型也需要保存配置。例如公屏模型除 `userName` 外，还应保存对应的 `userColorfulNickname`；系统提示文本中包含用户昵称时，还应保存昵称文本、颜色配置和昵称在整段文字中的范围。

## 8. 推荐处理流程

```text
拿到 user_nickname
        |
        v
读取同级 user_colorful_nickname
        |
        v
配置为空或没有有效颜色？ ---- 是 ----> 使用原普通昵称样式
        |
        否
        v
type=solid 或仅一个有效颜色？ -- 是 --> 使用第一个颜色
        |
        否
        v
按 direction 和 color[] 渲染昵称范围渐变
```

## 9. 对接检查清单

- [ ] 商城增加“彩色昵称”分类，请求 `category=user_colorful`。
- [ ] 商城模型将 `ornament_attributes` 按对象解析。
- [ ] 点击商品后使用商品配置预览当前用户昵称。
- [ ] 所有包含 `user_nickname` 的 HTTP、IM、Socket 数据模型增加同级 `user_colorful_nickname`。
- [ ] 本地转换模型、通知模型、公屏模型完整透传颜色配置。
- [ ] 所有直接显示昵称的位置调用公共渲染组件。
- [ ] 昵称嵌入整段文案时只渲染昵称范围。
- [ ] Cell 复用时清理旧的颜色、渐变层和 mask。
- [ ] 空配置、非法颜色、单色渐变均有降级处理。

## 10. 联调验收用例

| 用例 | 期望结果 |
| --- | --- |
| `user_colorful_nickname=null` | 显示普通昵称，颜色沿用原 UI |
| `color=[]` | 显示普通昵称，不闪退 |
| `type=solid`，一个颜色 | 整个昵称显示指定纯色 |
| `type=solid`，多个颜色 | 只使用第一个有效颜色 |
| `type=gradient`，一个颜色 | 按纯色显示 |
| 左右、右左、上下、下上渐变 | 渐变方向与配置一致 |
| `color` 含非法值 | 忽略非法值；没有有效颜色时显示普通昵称 |
| 文案为“昵称的直播间” | 只给昵称着色，“的直播间”保持原样 |
| 列表快速滚动及 Cell 复用 | 无上一个用户颜色残留 |
| 商城点击不同彩色昵称商品 | 弹窗展示对应商品的 `ornament_attributes` 效果 |

