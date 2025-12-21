# 附魔 - 魔咒
![](https://zh.minecraft.wiki/images/Disambig_gray.svg?1bb41)本条目介绍的是适用于物品的效果。关于为物品随机生成魔咒的操作，请见“ **[附魔（物品修饰）](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%EF%BC%88%E7%89%A9%E5%93%81%E4%BF%AE%E9%A5%B0%EF%BC%89 "附魔（物品修饰）")**”；关于其他含义，请见“ **[附魔（消歧义）](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%EF%BC%88%E6%B6%88%E6%AD%A7%E4%B9%89%EF%BC%89 "附魔（消歧义）")**”。

![](https://zh.minecraft.wiki/images/Disambig_gray.svg?1bb41)本条目介绍的是Minecraft中的游戏机制。关于Minecraft Dungeons中的游戏机制，请见“ **[Minecraft Dungeons:附魔](https://zh.minecraft.wiki/w/Dungeons:%E9%99%84%E9%AD%94 "Dungeons:附魔")**”。

[![](https://zh.minecraft.wiki/images/Enchanted_Iron_Pickaxe.gif?726aa)](https://zh.minecraft.wiki/w/File:Enchanted_Iron_Pickaxe.gif) 带光效的附魔铁镐

**魔咒（Enchantment）** 是适用于 [物品](https://zh.minecraft.wiki/w/%E7%89%A9%E5%93%81 "物品") 的额外效果，能够为物品提供多种功能。具有魔咒的物品被称为 **附魔物品（Enchanted Item）**。

## 目录

- [1机制](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E6%9C%BA%E5%88%B6)
  - [1.1魔咒属性](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E9%AD%94%E5%92%92%E5%B1%9E%E6%80%A7)
  - [1.2附魔书](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E9%99%84%E9%AD%94%E4%B9%A6)
- [2获取附魔物品](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E8%8E%B7%E5%8F%96%E9%99%84%E9%AD%94%E7%89%A9%E5%93%81)
  - [2.1自然生成](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E8%87%AA%E7%84%B6%E7%94%9F%E6%88%90)
  - [2.2附魔](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E9%99%84%E9%AD%94)
  - [2.3铁砧](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E9%93%81%E7%A0%A7)
  - [2.4物品修复](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E7%89%A9%E5%93%81%E4%BF%AE%E5%A4%8D)
  - [2.5作弊与命令](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E4%BD%9C%E5%BC%8A%E4%B8%8E%E5%91%BD%E4%BB%A4)
- [3移除物品魔咒](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E7%A7%BB%E9%99%A4%E7%89%A9%E5%93%81%E9%AD%94%E5%92%92)
- [4所有魔咒](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E6%89%80%E6%9C%89%E9%AD%94%E5%92%92)
  - [4.1宝藏型魔咒](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E5%AE%9D%E8%97%8F%E5%9E%8B%E9%AD%94%E5%92%92)
  - [4.2魔咒的适用性](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E9%AD%94%E5%92%92%E7%9A%84%E9%80%82%E7%94%A8%E6%80%A7)
    - [4.2.1手持物品魔咒](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E6%89%8B%E6%8C%81%E7%89%A9%E5%93%81%E9%AD%94%E5%92%92)
    - [4.2.2盔甲位物品魔咒](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E7%9B%94%E7%94%B2%E4%BD%8D%E7%89%A9%E5%93%81%E9%AD%94%E5%92%92)
- [5数据驱动](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E6%95%B0%E6%8D%AE%E9%A9%B1%E5%8A%A8)
- [6历史](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E5%8E%86%E5%8F%B2)
- [7参考](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E5%8F%82%E8%80%83)
- [8导航](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?variant=zh-cn#%E5%AF%BC%E8%88%AA)

## 机制\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=1&veaction=edit "编辑章节：机制") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=1 "编辑章节的源代码： 机制")\]

魔咒是普适于所有物品的机制，存储在物品的物品数据中。

所有物品都可以具有任意魔咒并生效，但为物品添加魔咒会受到许多因素的限制。

常见的可附魔物品包括 [盔甲](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")、 [工具](https://zh.minecraft.wiki/w/%E5%B7%A5%E5%85%B7 "工具")、 [武器](https://zh.minecraft.wiki/w/%E6%AD%A6%E5%99%A8 "武器")； [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")、 [磁石指针](https://zh.minecraft.wiki/w/%E7%A3%81%E7%9F%B3%E6%8C%87%E9%92%88 "磁石指针") 等其他物品也可以获得一些魔咒。

具有魔咒的物品会获得 [稀有度](https://zh.minecraft.wiki/w/%E7%A8%80%E6%9C%89%E5%BA%A6 "稀有度") 提升和 [光效](https://zh.minecraft.wiki/w/%E5%85%89%E6%95%88 "光效")。

### 魔咒属性\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=2&veaction=edit "编辑章节：魔咒属性") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=2 "编辑章节的源代码： 魔咒属性")\]

物品上的每一个魔咒仅有一个属性：

- **等级** 决定了许多魔咒的效果强度。

  - 魔咒数据能存储的最高等级是255\[仅 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版")\]或32767\[仅 [基岩版](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88 "基岩版")\]。

魔咒有以下基本属性：

- 魔咒的 **适用物品** 限定了哪些物品可被添加上该魔咒；该魔咒是这些物品的 **适用魔咒**，而这些物品也即该魔咒的 **适用物品**。
- 魔咒的 **可附魔物品** 限定了哪些物品在经过附魔后可添加上该魔咒。该属性仅限定了该魔咒在“附魔”情境下所被附加到的载体，在其他情境下，通过某种方法，该魔咒可能被允许附加到任何载体上。

  - 绝大多数魔咒的可附魔物品与适用物品是相同的； [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版") 有以下例外：

    - [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利")、 [亡灵杀手](https://zh.minecraft.wiki/w/%E4%BA%A1%E7%81%B5%E6%9D%80%E6%89%8B "亡灵杀手")、 [节肢杀手](https://zh.minecraft.wiki/w/%E8%8A%82%E8%82%A2%E6%9D%80%E6%89%8B "节肢杀手") 排除了 [斧](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")。
    - [火焰附加](https://zh.minecraft.wiki/w/%E7%81%AB%E7%84%B0%E9%99%84%E5%8A%A0 "火焰附加")、 [亡灵杀手](https://zh.minecraft.wiki/w/%E4%BA%A1%E7%81%B5%E6%9D%80%E6%89%8B "亡灵杀手")、 [节肢杀手](https://zh.minecraft.wiki/w/%E8%8A%82%E8%82%A2%E6%9D%80%E6%89%8B "节肢杀手") 排除了 [重锤](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤")。
    - [荆棘](https://zh.minecraft.wiki/w/%E8%8D%86%E6%A3%98 "荆棘") 排除了 [头盔](https://zh.minecraft.wiki/w/%E5%A4%B4%E7%9B%94 "头盔")、 [护腿](https://zh.minecraft.wiki/w/%E6%8A%A4%E8%85%BF "护腿")、 [靴子](https://zh.minecraft.wiki/w/%E9%9D%B4%E5%AD%90 "靴子")。
- 魔咒不能与 **不共存魔咒** 被添加到同一个物品上。
- 魔咒的等级不能超过 **最大等级**。

  - 魔咒的最大等级为I级时，I级的该魔咒不会在 [提示框](https://zh.minecraft.wiki/w/%E6%8F%90%E7%A4%BA%E6%A1%86 "提示框") 中显示等级。
- 魔咒的 **出现条件** 限制了为物品添加该魔咒的方式。

  - **宝藏魔咒** 意味着附魔台、村民售卖的装备、生物天然装备的附魔过程不能提供该魔咒。
  - **无法交易获得** 意味着村民的交易选项不能提供具有该魔咒的物品。
  - **无法以战利品获得** 意味着战利品生成（如 [箱子战利品](https://zh.minecraft.wiki/w/%E7%AE%B1%E5%AD%90%E6%88%98%E5%88%A9%E5%93%81 "箱子战利品") 和 [钓鱼](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC "钓鱼")）的附魔过程不能提供该魔咒。

    - 部分战利品会直接生成包含指定魔咒的物品，不使用附魔过程，从而使该魔咒可以通过战利品获取。
- 魔咒的每个等级的 **修正附魔等级范围** 由 **最小修正附魔等级** 和 **最大修正附魔等级** 构成，决定了在 [附魔](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%EF%BC%88%E7%89%A9%E5%93%81%E4%BF%AE%E9%A5%B0%EF%BC%89 "附魔（物品修饰）") 过程中，根据附魔操作的修正附魔等级，该魔咒的这个等级是否会可以被附魔选中；最小修正附魔等级还决定了 [砂轮](https://zh.minecraft.wiki/w/%E7%A0%82%E8%BD%AE "砂轮") 移除该魔咒时提供的 [经验值](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E5%80%BC "经验值")。

  - 一部分魔咒的高等级具有极高的最小修正附魔等级，导致物品无法通过附魔台的30级附魔得到它们，如 [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利") V和 [荆棘](https://zh.minecraft.wiki/w/%E8%8D%86%E6%A3%98 "荆棘") III，但其他方式（如 [末地城](https://zh.minecraft.wiki/w/%E6%9C%AB%E5%9C%B0%E5%9F%8E "末地城") 战利品的39级附魔、村民交易选项、或通过 [铁砧](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7 "铁砧") 直接添加魔咒）仍然可以提供这些魔咒。
  - 在 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版") 中， [快速装填](https://zh.minecraft.wiki/w/%E5%BF%AB%E9%80%9F%E8%A3%85%E5%A1%AB "快速装填") III的修正附魔等级范围为52–50，因此也无法通过附魔获得。
- 魔咒的 **挑选权重** 决定了在附魔过程中，根据修正附魔等级决定了可选魔咒后，魔咒最终会被选中的相对权重。
- 魔咒的 **合并魔咒花费** 决定了在铁砧上为其他物品添加该魔咒需要消耗的 [经验等级](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E7%AD%89%E7%BA%A7 "经验等级")。
- 少数魔咒是 **诅咒**，在提示框中的文本颜色为红色，且不能通过通常的方式从物品上移除。

### 附魔书\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=3&veaction=edit "编辑章节：附魔书") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=3 "编辑章节的源代码： 附魔书")\]

参见： [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")

[附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书") 是专门用于存储魔咒的物品。所有魔咒都可以被添加到附魔书上，无论其适用物品。

附魔书的主要用途是在 [铁砧](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7 "铁砧") 上作为牺牲物品来为目标物品添加魔咒。

在 [铁砧](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7 "铁砧") 中使用附魔书来获得同样的魔咒所需要的经验消耗要比结合物品少得多。但因为制作附魔书本身也需要消耗经验等级，且附魔书的附魔能力不高，而直接附魔物品有概率同时得到多个魔咒，所以 **不建议** 有意制作附魔书后将其与物品合并。

附魔书的最大优势在于可以将针对某类工具的魔咒囤积起来日后使用，或从 [图书管理员](https://zh.minecraft.wiki/w/%E5%9B%BE%E4%B9%A6%E7%AE%A1%E7%90%86%E5%91%98 "图书管理员") 购买大量需要的魔咒。而且附魔书可以进行 **受控** 的魔咒组合，例如，“精准采集”附魔书可以为斧、镐或锹附魔，玩家可以随意选择将该附魔书用在哪一种工具上。

附魔书存储魔咒的实现与其他具有魔咒的物品有诸多不同：

- 在 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版") 中，附魔书使用自己专有的物品数据来存储魔咒，物品本身并不是附魔物品，因此附魔书存储的魔咒不会产生效果。
- 在 [基岩版](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88 "基岩版") 中，附魔书直接具有魔咒。大多数魔咒都不在附魔书上生效，但 [抢夺](https://zh.minecraft.wiki/w/%E6%8A%A2%E5%A4%BA "抢夺")、 [时运](https://zh.minecraft.wiki/w/%E6%97%B6%E8%BF%90 "时运") 会在一些情况下生效，如可以使用具有抢夺的附魔书击杀生物以获取更多掉落物。

## 获取附魔物品\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=4&veaction=edit "编辑章节：获取附魔物品") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=4 "编辑章节的源代码： 获取附魔物品")\]

### 自然生成\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=5&veaction=edit "编辑章节：自然生成") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=5 "编辑章节的源代码： 自然生成")\]

许多物品在生成时就具有魔咒：

以下途径获得的物品具有单一的魔咒。这些途径生成的魔咒不使用 [附魔（物品修饰）](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%EF%BC%88%E7%89%A9%E5%93%81%E4%BF%AE%E9%A5%B0%EF%BC%89 "附魔（物品修饰）") 机制。若无特殊说明，则所有魔咒出现的概率相同，可以施加的宝藏型魔咒有 [经验修补](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E4%BF%AE%E8%A1%A5 "经验修补")、 [冰霜行者](https://zh.minecraft.wiki/w/%E5%86%B0%E9%9C%9C%E8%A1%8C%E8%80%85 "冰霜行者")、 [绑定诅咒](https://zh.minecraft.wiki/w/%E7%BB%91%E5%AE%9A%E8%AF%85%E5%92%92 "绑定诅咒") 和 [消失诅咒](https://zh.minecraft.wiki/w/%E6%B6%88%E5%A4%B1%E8%AF%85%E5%92%92 "消失诅咒")，魔咒出现概率与魔咒的等级无关。

- 搜寻 [废弃矿井](https://zh.minecraft.wiki/w/%E5%BA%9F%E5%BC%83%E7%9F%BF%E4%BA%95 "废弃矿井")、 [地牢](https://zh.minecraft.wiki/w/%E5%9C%B0%E7%89%A2 "地牢")、 [沙漠神殿](https://zh.minecraft.wiki/w/%E6%B2%99%E6%BC%A0%E7%A5%9E%E6%AE%BF "沙漠神殿")、 [掠夺者前哨站](https://zh.minecraft.wiki/w/%E6%8E%A0%E5%A4%BA%E8%80%85%E5%89%8D%E5%93%A8%E7%AB%99 "掠夺者前哨站")、 [林地府邸](https://zh.minecraft.wiki/w/%E6%9E%97%E5%9C%B0%E5%BA%9C%E9%82%B8 "林地府邸")、大型 [海底废墟](https://zh.minecraft.wiki/w/%E6%B5%B7%E5%BA%95%E5%BA%9F%E5%A2%9F "海底废墟")、 [远古城市](https://zh.minecraft.wiki/w/%E8%BF%9C%E5%8F%A4%E5%9F%8E%E5%B8%82 "远古城市") 等 [结构](https://zh.minecraft.wiki/w/%E7%BB%93%E6%9E%84 "结构") 中的 [箱子](https://zh.minecraft.wiki/w/%E7%AE%B1%E5%AD%90 "箱子")，获得其中的 [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")。
- [图书管理员](https://zh.minecraft.wiki/w/%E5%9B%BE%E4%B9%A6%E7%AE%A1%E7%90%86%E5%91%98 "图书管理员") 村民的许多 [交易](https://zh.minecraft.wiki/w/%E4%BA%A4%E6%98%93 "交易") 选项会提供附魔书。
- [废弃传送门](https://zh.minecraft.wiki/w/%E5%BA%9F%E5%BC%83%E4%BC%A0%E9%80%81%E9%97%A8 "废弃传送门") 的箱子中的金质装备、 [试炼密室](https://zh.minecraft.wiki/w/%E8%AF%95%E7%82%BC%E5%AF%86%E5%AE%A4 "试炼密室") 柱廊木桶中的 [铁斧](https://zh.minecraft.wiki/w/%E9%93%81%E6%96%A7 "铁斧")、 [试炼密室](https://zh.minecraft.wiki/w/%E8%AF%95%E7%82%BC%E5%AF%86%E5%AE%A4 "试炼密室") 交叉口木桶中的 [钻石斧](https://zh.minecraft.wiki/w/%E9%92%BB%E7%9F%B3%E6%96%A7 "钻石斧") 附有随机魔咒。
- 在袭击中生成的 [掠夺者](https://zh.minecraft.wiki/w/%E6%8E%A0%E5%A4%BA%E8%80%85 "掠夺者") 携带的 [弩](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩") 可能会附有 [快速装填](https://zh.minecraft.wiki/w/%E5%BF%AB%E9%80%9F%E8%A3%85%E5%A1%AB "快速装填") I（第4-5波）或 [快速装填](https://zh.minecraft.wiki/w/%E5%BF%AB%E9%80%9F%E8%A3%85%E5%A1%AB "快速装填") II（第6-8波）；袭击中生成的 [卫道士](https://zh.minecraft.wiki/w/%E5%8D%AB%E9%81%93%E5%A3%AB "卫道士") 携带的 [铁斧](https://zh.minecraft.wiki/w/%E9%93%81%E6%96%A7 "铁斧") 可能会附有 [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利") I（第1-5波）或 [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利") II（第6-8波）。
- 搜寻 [堡垒遗迹](https://zh.minecraft.wiki/w/%E5%A0%A1%E5%9E%92%E9%81%97%E8%BF%B9 "堡垒遗迹") 结构中的箱子，获得附有随机等级的 [灵魂疾行](https://zh.minecraft.wiki/w/%E7%81%B5%E9%AD%82%E7%96%BE%E8%A1%8C "灵魂疾行") 的附魔书。
- 使用 [金锭](https://zh.minecraft.wiki/w/%E9%87%91%E9%94%AD "金锭") 与 [猪灵](https://zh.minecraft.wiki/w/%E7%8C%AA%E7%81%B5 "猪灵") 进行 [以物易物](https://zh.minecraft.wiki/w/%E4%BB%A5%E7%89%A9%E6%98%93%E7%89%A9 "以物易物") 有概率获得附有随机等级的 [灵魂疾行](https://zh.minecraft.wiki/w/%E7%81%B5%E9%AD%82%E7%96%BE%E8%A1%8C "灵魂疾行") 的 [铁靴子](https://zh.minecraft.wiki/w/%E9%90%B5%E9%9D%B4 "铁靴子") 或 [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")。
- 搜寻 [远古城市](https://zh.minecraft.wiki/w/%E8%BF%9C%E5%8F%A4%E5%9F%8E%E5%B8%82 "远古城市") 结构中的箱子，获得附有随机等级的 [迅捷潜行](https://zh.minecraft.wiki/w/%E8%BF%85%E6%8D%B7%E6%BD%9C%E8%A1%8C "迅捷潜行") 的附魔书。
- 解锁 [试炼密室](https://zh.minecraft.wiki/w/%E8%AF%95%E7%82%BC%E5%AF%86%E5%AE%A4 "试炼密室") 结构中的 [不祥宝库](https://zh.minecraft.wiki/w/%E4%B8%8D%E7%A5%A5%E5%AE%9D%E5%BA%93 "不祥宝库")，获取附有 [风爆](https://zh.minecraft.wiki/w/%E9%A3%8E%E7%88%86 "风爆") I的附魔书。
- 解锁 [试炼密室](https://zh.minecraft.wiki/w/%E8%AF%95%E7%82%BC%E5%AF%86%E5%AE%A4 "试炼密室") 结构中的 [宝库](https://zh.minecraft.wiki/w/%E5%AE%9D%E5%BA%93 "宝库") 或搜寻其中的奖品箱，获得附有特定魔咒、等级随机的附魔书。

  - [宝库](https://zh.minecraft.wiki/w/%E5%AE%9D%E5%BA%93 "宝库") 和 [不祥宝库](https://zh.minecraft.wiki/w/%E4%B8%8D%E7%A5%A5%E5%AE%9D%E5%BA%93 "不祥宝库") 中的附魔书均可能附有 [激流](https://zh.minecraft.wiki/w/%E6%BF%80%E6%B5%81 "激流")、 [忠诚](https://zh.minecraft.wiki/w/%E5%BF%A0%E8%AF%9A "忠诚")、 [引雷](https://zh.minecraft.wiki/w/%E5%BC%95%E9%9B%B7 "引雷")、 [穿刺](https://zh.minecraft.wiki/w/%E7%A9%BF%E5%88%BA "穿刺") 或 [经验修补](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E4%BF%AE%E8%A1%A5 "经验修补")。
  - [宝库](https://zh.minecraft.wiki/w/%E5%AE%9D%E5%BA%93 "宝库") 中的附魔书还可能附有 [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利")、 [节肢杀手](https://zh.minecraft.wiki/w/%E8%8A%82%E8%82%A2%E6%9D%80%E6%89%8B "节肢杀手")、 [效率](https://zh.minecraft.wiki/w/%E6%95%88%E7%8E%87 "效率")、 [时运](https://zh.minecraft.wiki/w/%E6%97%B6%E8%BF%90 "时运")、 [精准采集](https://zh.minecraft.wiki/w/%E7%B2%BE%E5%87%86%E9%87%87%E9%9B%86 "精准采集") 或 [摔落缓冲](https://zh.minecraft.wiki/w/%E6%91%94%E8%90%BD%E7%BC%93%E5%86%B2 "摔落缓冲")。
  - [不祥宝库](https://zh.minecraft.wiki/w/%E4%B8%8D%E7%A5%A5%E5%AE%9D%E5%BA%93 "不祥宝库") 中的附魔书还可能附有 [破甲](https://zh.minecraft.wiki/w/%E7%A0%B4%E7%94%B2 "破甲")、 [致密](https://zh.minecraft.wiki/w/%E8%87%B4%E5%AF%86 "致密")。

以下途径获得的物品可能会具有多个魔咒。这些途径生成的魔咒使用 [附魔（物品修饰）](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%EF%BC%88%E7%89%A9%E5%93%81%E4%BF%AE%E9%A5%B0%EF%BC%89 "附魔（物品修饰）") 机制，且 [附魔等级](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E7%AD%89%E7%BA%A7 "附魔等级") 各不相同。通常来说，附魔等级越高，魔咒的等级越高，魔咒的数量也越多。

- 部分生物在生成时会持有附魔物品（如 [僵尸](https://zh.minecraft.wiki/w/%E5%83%B5%E5%B0%B8 "僵尸")、 [尸壳](https://zh.minecraft.wiki/w/%E5%B0%B8%E5%A3%B3 "尸壳")、[僵尸村民](https://zh.minecraft.wiki/w/%E5%83%B5%E5%B0%B8%E6%9D%91%E6%B0%91 "僵尸村民")\[仅 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版")\]、 [溺尸](https://zh.minecraft.wiki/w/%E6%BA%BA%E5%B0%B8 "溺尸")、 [卫道士](https://zh.minecraft.wiki/w/%E5%8D%AB%E9%81%93%E5%A3%AB "卫道士")、 [掠夺者](https://zh.minecraft.wiki/w/%E6%8E%A0%E5%A4%BA%E8%80%85 "掠夺者")、 [骷髅](https://zh.minecraft.wiki/w/%E9%AA%B7%E9%AB%85 "骷髅")、 [流浪者](https://zh.minecraft.wiki/w/%E6%B5%81%E6%B5%AA%E8%80%85 "流浪者")、 [沼骸](https://zh.minecraft.wiki/w/%E6%B2%BC%E9%AA%B8 "沼骸")、 [僵尸猪灵](https://zh.minecraft.wiki/w/%E5%83%B5%E5%B0%B8%E7%8C%AA%E7%81%B5 "僵尸猪灵") 和 [猪灵](https://zh.minecraft.wiki/w/%E7%8C%AA%E7%81%B5 "猪灵")）；杀死生物有机会使其天然装备掉落，获取其附魔物品。这些物品可以进行5-22级附魔，具体等级取决于 [副区域难度](https://zh.minecraft.wiki/w/%E5%89%AF%E5%8C%BA%E5%9F%9F%E9%9A%BE%E5%BA%A6 "副区域难度")，不能附有宝藏型魔咒。
- [盔甲匠](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2%E5%8C%A0 "盔甲匠") 村民售卖的 [钻石盔甲](https://zh.minecraft.wiki/w/%E9%92%BB%E7%9F%B3%E7%9B%94%E7%94%B2 "钻石盔甲")、 [渔夫](https://zh.minecraft.wiki/w/%E6%B8%94%E5%A4%AB "渔夫") 村民售卖的 [钓鱼竿](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿")、 [制箭师](https://zh.minecraft.wiki/w/%E5%88%B6%E7%AE%AD%E5%B8%88 "制箭师") 村民售卖的 [弓](https://zh.minecraft.wiki/w/%E5%BC%93 "弓") 和 [弩](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩")、 [工具匠](https://zh.minecraft.wiki/w/%E5%B7%A5%E5%85%B7%E5%8C%A0 "工具匠") 村民售卖的铁质或钻石质 [工具](https://zh.minecraft.wiki/w/%E5%B7%A5%E5%85%B7 "工具")、 [武器匠](https://zh.minecraft.wiki/w/%E6%AD%A6%E5%99%A8%E5%8C%A0 "武器匠") 村民售卖的铁质或钻石质 [武器](https://zh.minecraft.wiki/w/%E6%AD%A6%E5%99%A8 "武器")、流浪商人售卖的 [铁镐](https://zh.minecraft.wiki/w/%E9%93%81%E9%95%90 "铁镐")。这些物品可以进行5-19级附魔，不能附有宝藏型魔咒。
- [钓鱼](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC "钓鱼") 有概率得到附魔的 [钓鱼竿](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿")、 [弓](https://zh.minecraft.wiki/w/%E5%BC%93 "弓")、 [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")。这些物品可以进行30级附魔，可以附有宝藏型魔咒。
- 搜寻 [要塞](https://zh.minecraft.wiki/w/%E8%A6%81%E5%A1%9E "要塞")、 [丛林神庙](https://zh.minecraft.wiki/w/%E4%B8%9B%E6%9E%97%E7%A5%9E%E5%BA%99 "丛林神庙")、 [末地城](https://zh.minecraft.wiki/w/%E6%9C%AB%E5%9C%B0%E5%9F%8E "末地城")、 [远古城市](https://zh.minecraft.wiki/w/%E8%BF%9C%E5%8F%A4%E5%9F%8E%E5%B8%82 "远古城市")、 [试炼密室](https://zh.minecraft.wiki/w/%E8%AF%95%E7%82%BC%E5%AF%86%E5%AE%A4 "试炼密室") 等 [结构](https://zh.minecraft.wiki/w/%E7%BB%93%E6%9E%84 "结构") 中的 [箱子](https://zh.minecraft.wiki/w/%E7%AE%B1%E5%AD%90 "箱子")，获取其 [箱子战利品](https://zh.minecraft.wiki/w/%E7%AE%B1%E5%AD%90%E6%88%98%E5%88%A9%E5%93%81 "箱子战利品")。

  - [要塞](https://zh.minecraft.wiki/w/%E8%A6%81%E5%A1%9E "要塞")、 [丛林神庙](https://zh.minecraft.wiki/w/%E4%B8%9B%E6%9E%97%E7%A5%9E%E5%BA%99 "丛林神庙") 的箱子中的 [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书") 可以进行30级附魔。可以附有宝藏型魔咒。
  - [末地城](https://zh.minecraft.wiki/w/%E6%9C%AB%E5%9C%B0%E5%9F%8E "末地城") 的箱子中的铁质、钻石质 [装备](https://zh.minecraft.wiki/w/%E8%A3%85%E5%A4%87 "装备") 和 [远古城市](https://zh.minecraft.wiki/w/%E8%BF%9C%E5%8F%A4%E5%9F%8E%E5%B8%82 "远古城市") 的箱子中的 [铁护腿](https://zh.minecraft.wiki/w/%E9%93%81%E6%8A%A4%E8%85%BF "铁护腿") 可以进行20–39级附魔。可以附有宝藏型魔咒。
  - [试炼密室](https://zh.minecraft.wiki/w/%E8%AF%95%E7%82%BC%E5%AF%86%E5%AE%A4 "试炼密室") 的箱子战利品和 [宝库](https://zh.minecraft.wiki/w/%E5%AE%9D%E5%BA%93 "宝库") 战利品中的铁胸甲、铁斧可以进行0–10级附魔， [弓](https://zh.minecraft.wiki/w/%E5%BC%93 "弓") 可以进行5-15级附魔，弩可以进行5-20级附魔，钻石胸甲、钻石斧可以进行5-15级附魔。特别地， [不祥宝库](https://zh.minecraft.wiki/w/%E4%B8%8D%E7%A5%A5%E5%AE%9D%E5%BA%93 "不祥宝库") 中的钻石胸甲、钻石斧可以进行10-20级附魔，无附魔的弓和铁质装备。可以附有宝藏型魔咒。
  - [远古城市](https://zh.minecraft.wiki/w/%E8%BF%9C%E5%8F%A4%E5%9F%8E%E5%B8%82 "远古城市") 的箱子战利品中的钻石锄、钻石护腿可以进行30–50级附魔。可以附有宝藏型魔咒。

### 附魔\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=6&veaction=edit "编辑章节：附魔") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=6 "编辑章节的源代码： 附魔")\]

主条目： [附魔（物品修饰）](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%EF%BC%88%E7%89%A9%E5%93%81%E4%BF%AE%E9%A5%B0%EF%BC%89 "附魔（物品修饰）")

**附魔（Enchanting）** 是一种为不具有魔咒的物品随机生成一个或多个魔咒的方式。

附魔得到的魔咒取决于参数 **附魔等级** 和物品的属性 **附魔能力**。一般来说，这两个参数越大，物品得到的附魔品质趋于更好，数量趋于更多。

[附魔台](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E5%8F%B0 "附魔台") 提供了玩家可操作的附魔方式，通过消耗 [青金石](https://zh.minecraft.wiki/w/%E9%9D%92%E9%87%91%E7%9F%B3 "青金石") 和 [经验等级](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E7%AD%89%E7%BA%A7 "经验等级")，可以为大多数 **没有魔咒** 的物品添加一个或数个魔咒。为了提供更多和高等级的魔咒，附魔台还需要在附近设置 [书架](https://zh.minecraft.wiki/w/%E4%B9%A6%E6%9E%B6 "书架")。

然而，附魔台无法为物品添加 [宝藏型魔咒](https://zh.minecraft.wiki/w/%E5%AE%9D%E8%97%8F%E5%9E%8B%E9%AD%94%E5%92%92 "宝藏型魔咒") 或最小修正附魔等级过高的魔咒，如钻石剑无法被添加 [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利") V，钻石胸甲无法被添加 [荆棘](https://zh.minecraft.wiki/w/%E8%8D%86%E6%A3%98 "荆棘") III等。某魔咒的适用物品，但不是可附魔物品，无法添加该魔咒，详见上文。一些没有附魔能力的物品，如 [盾牌](https://zh.minecraft.wiki/w/%E7%9B%BE%E7%89%8C "盾牌")、 [剪刀](https://zh.minecraft.wiki/w/%E5%89%AA%E5%88%80 "剪刀")、 [刷子](https://zh.minecraft.wiki/w/%E5%88%B7%E5%AD%90 "刷子")、 [打火石](https://zh.minecraft.wiki/w/%E6%89%93%E7%81%AB%E7%9F%B3 "打火石")、 [胡萝卜钓竿](https://zh.minecraft.wiki/w/%E8%83%A1%E8%90%9D%E5%8D%9C%E9%92%93%E7%AB%BF "胡萝卜钓竿")、 [诡异菌钓竿](https://zh.minecraft.wiki/w/%E8%AF%A1%E5%BC%82%E8%8F%8C%E9%92%93%E7%AB%BF "诡异菌钓竿")、 [鞘翅](https://zh.minecraft.wiki/w/%E9%9E%98%E7%BF%85 "鞘翅") 等无法使用附魔的方式添加魔咒。这些情况下，玩家可以使用 [铁砧](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7 "铁砧") 为物品添加魔咒。

附魔台、多数附魔战利品、生物天然装备均使用附魔来为物品添加魔咒。 [书](https://zh.minecraft.wiki/w/%E4%B9%A6 "书") 可以通过附魔变为 [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")，用于在 [铁砧](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7 "铁砧") 上提供魔咒。

### 铁砧\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=7&veaction=edit "编辑章节：铁砧") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=7 "编辑章节的源代码： 铁砧")\]

主条目： [铁砧机制](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7%E6%9C%BA%E5%88%B6 "铁砧机制")

[铁砧](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7 "铁砧") 通过消耗 [经验等级](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E7%AD%89%E7%BA%A7 "经验等级") 和一个 **牺牲物品**，可以为一个物品（称作 **目标物品**）添加牺牲物品的魔咒。

在铁砧上使用的牺牲物品必须和目标物品完全相同（例如，铁镐和钻石镐不能合并）或者是一个 [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")。牺牲物品是附魔书时，合并魔咒需要的经验等级更少。

用附魔为物品添加魔咒的方式存在随机性和局限性，通常难以满足玩家的需求。此时通过铁砧操作来为物品添加魔咒是必要的。然而，即使使用铁砧，也无法为目标物品添加不适用的魔咒或与原有魔咒不共存的魔咒。

在铁砧上进行操作会为物品增加“累积惩罚”，导致物品在铁砧上进行操作需要消耗的经验等级大量增加。 [生存模式](https://zh.minecraft.wiki/w/%E7%94%9F%E5%AD%98%E6%A8%A1%E5%BC%8F "生存模式") 中，当一次操作需要的经验等级大于等于40级时，铁砧会拒绝进行此操作，并提示“过于昂贵！”， [创造模式](https://zh.minecraft.wiki/w/%E5%88%9B%E9%80%A0%E6%A8%A1%E5%BC%8F "创造模式") 则无视此限制。因此，玩家要合理规划自己的操作以节省经验等级。

在 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版") 中，在创造模式中使用 [铁砧](https://zh.minecraft.wiki/w/%E9%93%81%E7%A0%A7 "铁砧") 结合魔咒可以让魔咒被添加到不适用的物品上，但仍不能添加与原有魔咒不共存的魔咒。

### 物品修复\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=8&veaction=edit "编辑章节：物品修复") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=8 "编辑章节的源代码： 物品修复")\]

通过 [合成](https://zh.minecraft.wiki/w/%E5%90%88%E6%88%90 "合成") 和 [砂轮](https://zh.minecraft.wiki/w/%E7%A0%82%E8%BD%AE "砂轮") 进行的 [物品修复](https://zh.minecraft.wiki/w/%E7%89%A9%E5%93%81%E4%BF%AE%E5%A4%8D "物品修复") 会合并两个物品的魔咒，不过绝大多数魔咒都会被物品修复移除，因此物品修复只能用于合并两个物品的诅咒魔咒。

### 作弊与命令\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=9&veaction=edit "编辑章节：作弊与命令") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=9 "编辑章节的源代码： 作弊与命令")\]

在 [创造模式物品栏](https://zh.minecraft.wiki/w/%E5%88%9B%E9%80%A0%E6%A8%A1%E5%BC%8F%E7%89%A9%E5%93%81%E6%A0%8F "创造模式物品栏") 中可以获取所有魔咒的对应 [附魔书](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%E4%B9%A6 "附魔书")。

`/enchant`可以为执行者的主手物品添加魔咒，且受到魔咒的适用物品、最大等级、不共存魔咒的限制。

`/give`在给予玩家物品时，可以通过指定物品的`enchantments`或`stored_enchantment` [数据组件](https://zh.minecraft.wiki/w/%E6%95%B0%E6%8D%AE%E7%BB%84%E4%BB%B6 "数据组件") 来指定该物品的魔咒。该方法不受以上限制。

`/item`可以通过某些 [物品修饰器](https://zh.minecraft.wiki/w/%E7%89%A9%E5%93%81%E4%BF%AE%E9%A5%B0%E5%99%A8 "物品修饰器") 来修改方块或生物的槽位中的物品具有的魔咒，或为物品添加随机等级、随机种类的魔咒，或使用 [附魔（物品修饰）](https://zh.minecraft.wiki/w/%E9%99%84%E9%AD%94%EF%BC%88%E7%89%A9%E5%93%81%E4%BF%AE%E9%A5%B0%EF%BC%89 "附魔（物品修饰）") 机制进行附魔。该方法不受以上限制。

`/data`可以通过修改方块（如箱子、熔炉）或生物 [物品栏](https://zh.minecraft.wiki/w/%E7%89%A9%E5%93%81%E6%A0%8F "物品栏") 的某 [槽位](https://zh.minecraft.wiki/w/%E6%A7%BD%E4%BD%8D "槽位") 中的物品的数据组件修改该物品的魔咒。该方法不受以上限制。

## 移除物品魔咒\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=10&veaction=edit "编辑章节：移除物品魔咒") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=10 "编辑章节的源代码： 移除物品魔咒")\]

物品上所有不是诅咒的魔咒可以通过以下方式被移除：

- 通过 [合成](https://zh.minecraft.wiki/w/%E5%90%88%E6%88%90 "合成") 来合并两个物品。
- 通过 [砂轮](https://zh.minecraft.wiki/w/%E7%A0%82%E8%BD%AE "砂轮") 进行祛魔或合并两个物品，并根据移除的魔咒的修正附魔等级提供 [经验值](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E5%80%BC "经验值")。

[方块](https://zh.minecraft.wiki/w/%E6%96%B9%E5%9D%97 "方块") 被放置后损失其所有魔咒。

## 所有魔咒

参见： [Java版数据值 § 魔咒](https://zh.minecraft.wiki/w/Java%E7%89%88%E6%95%B0%E6%8D%AE%E5%80%BC#%E9%AD%94%E5%92%92 "Java版数据值")、​ [基岩版数据值 § 魔咒ID](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88%E6%95%B0%E6%8D%AE%E5%80%BC#%E9%AD%94%E5%92%92ID "基岩版数据值") 以及 [教程:最佳附魔指南](https://zh.minecraft.wiki/w/Tutorial:%E6%9C%80%E4%BD%B3%E9%99%84%E9%AD%94%E6%8C%87%E5%8D%97 "Tutorial:最佳附魔指南")

下表列出了所有的魔咒及其适用的物品。

| 名称 | 最高等级 | 描述 | 适用物品 |
| --- | --- | --- | --- |
| [水下速掘](https://zh.minecraft.wiki/w/%E6%B0%B4%E4%B8%8B%E9%80%9F%E6%8E%98 "水下速掘") | I | 加快水下挖掘速度 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [节肢杀手](https://zh.minecraft.wiki/w/%E8%8A%82%E8%82%A2%E6%9D%80%E6%89%8B "节肢杀手") | V | 对 [节肢生物](https://zh.minecraft.wiki/w/%E8%8A%82%E8%82%A2%E7%94%9F%E7%89%A9 "节肢生物") 造成额外伤害并附加缓慢效果 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [爆炸保护](https://zh.minecraft.wiki/w/%E7%88%86%E7%82%B8%E4%BF%9D%E6%8A%A4 "爆炸保护") | IV | 减少爆炸伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [破甲](https://zh.minecraft.wiki/w/%E7%A0%B4%E7%94%B2 "破甲") | IV | 降低攻击目标的护甲值对攻击伤害的减少效果 | [![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤") |
| [引雷](https://zh.minecraft.wiki/w/%E5%BC%95%E9%9B%B7 "引雷") | I | 使三叉戟击中实体时召唤闪电，仅在雷暴且被命中实体暴露于雨下时生效 | [![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟") |
| [绑定诅咒](https://zh.minecraft.wiki/w/%E7%BB%91%E5%AE%9A%E8%AF%85%E5%92%92 "绑定诅咒") | I | 被诅咒物品穿在身上后无法卸下，玩家处于 [创造模式](https://zh.minecraft.wiki/w/%E5%88%9B%E9%80%A0%E6%A8%A1%E5%BC%8F "创造模式") 则不受此影响 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_elytra.png?2388a)](https://zh.minecraft.wiki/w/%E9%9E%98%E7%BF%85 "鞘翅")[![](https://zh.minecraft.wiki/images/BlockSprite_carved-pumpkin.png?3db59)](https://zh.minecraft.wiki/w/%E5%8D%97%E7%93%9C "南瓜")[![](https://zh.minecraft.wiki/images/BlockSprite_all-heads.png?dc1e4)](https://zh.minecraft.wiki/w/%E7%94%9F%E7%89%A9%E5%A4%B4%E9%A2%85 "生物头颅")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [消失诅咒](https://zh.minecraft.wiki/w/%E6%B6%88%E5%A4%B1%E8%AF%85%E5%92%92 "消失诅咒") | I | 被诅咒物品会在玩家死亡时消失<br>（“ [死亡后保留物品栏](https://zh.minecraft.wiki/w/%E6%B8%B8%E6%88%8F%E8%A7%84%E5%88%99/keepInventory "游戏规则/keepInventory")”（`keepInventory`）开启时） | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-pickaxe.png?b166c)](https://zh.minecraft.wiki/w/%E9%95%90 "镐")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-shovel.png?bb881)](https://zh.minecraft.wiki/w/%E9%94%B9 "锹")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_fishing-rod.png?d4afc)](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿")[![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓")[![](https://zh.minecraft.wiki/images/ItemSprite_crossbow.png?36e66)](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩")[![](https://zh.minecraft.wiki/images/ItemSprite_hoe.png?ae57b)](https://zh.minecraft.wiki/w/%E9%94%84 "锄")[![](https://zh.minecraft.wiki/images/ItemSprite_shears.png?a7b9e)](https://zh.minecraft.wiki/w/%E5%89%AA%E5%88%80 "剪刀")[![](https://zh.minecraft.wiki/images/ItemSprite_flint-and-steel.png?536b8)](https://zh.minecraft.wiki/w/%E6%89%93%E7%81%AB%E7%9F%B3 "打火石")[![](https://zh.minecraft.wiki/images/ItemSprite_carrot-on-a-stick.png?db776)](https://zh.minecraft.wiki/w/%E8%83%A1%E8%90%9D%E5%8D%9C%E9%92%93%E7%AB%BF "胡萝卜钓竿")[![](https://zh.minecraft.wiki/images/ItemSprite_shield.png?64fc2)](https://zh.minecraft.wiki/w/%E7%9B%BE%E7%89%8C "盾牌")[![](https://zh.minecraft.wiki/images/ItemSprite_elytra.png?2388a)](https://zh.minecraft.wiki/w/%E9%9E%98%E7%BF%85 "鞘翅")[![](https://zh.minecraft.wiki/images/BlockSprite_carved-pumpkin.png?3db59)](https://zh.minecraft.wiki/w/%E5%8D%97%E7%93%9C "南瓜")[![](https://zh.minecraft.wiki/images/BlockSprite_all-heads.png?dc1e4)](https://zh.minecraft.wiki/w/%E7%94%9F%E7%89%A9%E5%A4%B4%E9%A2%85 "生物头颅")[![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳")[![](https://zh.minecraft.wiki/images/ItemSprite_compass.png?d0ce5)](https://zh.minecraft.wiki/w/%E6%8C%87%E5%8D%97%E9%92%88 "指南针")[![](https://zh.minecraft.wiki/images/ItemSprite_warped-fungus-on-a-stick.png?c1bcb)](https://zh.minecraft.wiki/w/%E8%AF%A1%E5%BC%82%E8%8F%8C%E9%92%93%E7%AB%BF "诡异菌钓竿")[![](https://zh.minecraft.wiki/images/ItemSprite_brush.png?96b85)](https://zh.minecraft.wiki/w/%E5%88%B7%E5%AD%90 "刷子")[![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\][![](https://zh.minecraft.wiki/images/ItemSprite_recovery-compass.png?90905)](https://zh.minecraft.wiki/w/%E8%BF%BD%E6%BA%AF%E6%8C%87%E9%92%88 "追溯指针")\[仅 [基岩版](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88 "基岩版")\] |
| [致密](https://zh.minecraft.wiki/w/%E8%87%B4%E5%AF%86 "致密") | V | 增加重锤下落攻击所造成的伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤") |
| [深海探索者](https://zh.minecraft.wiki/w/%E6%B7%B1%E6%B5%B7%E6%8E%A2%E7%B4%A2%E8%80%85 "深海探索者") | III | 增加水下行走速度 | [![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲") |
| [效率](https://zh.minecraft.wiki/w/%E6%95%88%E7%8E%87 "效率") | V | 加快挖掘速度 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-pickaxe.png?b166c)](https://zh.minecraft.wiki/w/%E9%95%90 "镐")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-shovel.png?bb881)](https://zh.minecraft.wiki/w/%E9%94%B9 "锹")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_hoe.png?ae57b)](https://zh.minecraft.wiki/w/%E9%94%84 "锄")[![](https://zh.minecraft.wiki/images/ItemSprite_shears.png?a7b9e)](https://zh.minecraft.wiki/w/%E5%89%AA%E5%88%80 "剪刀") |
| [摔落缓冲](https://zh.minecraft.wiki/w/%E6%91%94%E8%90%BD%E7%BC%93%E5%86%B2 "摔落缓冲") | IV | 减少摔落伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲") |
| [火焰附加](https://zh.minecraft.wiki/w/%E7%81%AB%E7%84%B0%E9%99%84%E5%8A%A0 "火焰附加") | II | 使被攻击目标着火 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [火焰保护](https://zh.minecraft.wiki/w/%E7%81%AB%E7%84%B0%E4%BF%9D%E6%8A%A4 "火焰保护") | IV | 减少火焰伤害和着火时间 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [火矢](https://zh.minecraft.wiki/w/%E7%81%AB%E7%9F%A2 "火矢") | I | 使射出的箭矢着火 | [![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓") |
| [时运](https://zh.minecraft.wiki/w/%E6%97%B6%E8%BF%90 "时运") | III | 增加方块掉落物的数量或概率 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-pickaxe.png?b166c)](https://zh.minecraft.wiki/w/%E9%95%90 "镐")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-shovel.png?bb881)](https://zh.minecraft.wiki/w/%E9%94%B9 "锹")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_hoe.png?ae57b)](https://zh.minecraft.wiki/w/%E9%94%84 "锄") |
| [冰霜行者](https://zh.minecraft.wiki/w/%E5%86%B0%E9%9C%9C%E8%A1%8C%E8%80%85 "冰霜行者") | II | 使在水面行走时产生霜冰，且不会受到 [岩浆块](https://zh.minecraft.wiki/w/%E5%B2%A9%E6%B5%86%E5%9D%97 "岩浆块") 和 [营火](https://zh.minecraft.wiki/w/%E8%90%A5%E7%81%AB "营火") 的伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲") |
| [穿刺](https://zh.minecraft.wiki/w/%E7%A9%BF%E5%88%BA "穿刺") | V | 对水生生物\[仅 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版")\]或接触水和雨的生物\[仅 [基岩版](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88 "基岩版")\]造成额外伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟") |
| [无限](https://zh.minecraft.wiki/w/%E6%97%A0%E9%99%90 "无限") | I | 射箭时不会消耗普通箭矢 | [![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓") |
| [击退](https://zh.minecraft.wiki/w/%E5%87%BB%E9%80%80 "击退") | II | 增加击退距离 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [抢夺](https://zh.minecraft.wiki/w/%E6%8A%A2%E5%A4%BA "抢夺") | III | 增加生物掉落物的数量或概率 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [忠诚](https://zh.minecraft.wiki/w/%E5%BF%A0%E8%AF%9A "忠诚") | III | 使掷出后的 [三叉戟](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟") 返回，魔咒等级越高，三叉戟返回所需时间越短 | [![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟") |
| [海之眷顾](https://zh.minecraft.wiki/w/%E6%B5%B7%E4%B9%8B%E7%9C%B7%E9%A1%BE "海之眷顾") | III | 增加钓鱼时获得宝藏的概率 | [![](https://zh.minecraft.wiki/images/ItemSprite_fishing-rod.png?d4afc)](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿") |
| [突进](https://zh.minecraft.wiki/w/%E7%AA%81%E8%BF%9B "突进")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] | III | 增幅矛的戳刺攻击。 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [饵钓](https://zh.minecraft.wiki/w/%E9%A5%B5%E9%92%93 "饵钓") | III | 减少钓鱼所需的时间 | [![](https://zh.minecraft.wiki/images/ItemSprite_fishing-rod.png?d4afc)](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿") |
| [经验修补](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E4%BF%AE%E8%A1%A5 "经验修补") | I | 损耗获得的经验以修补工具或盔甲的耐久度 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-pickaxe.png?b166c)](https://zh.minecraft.wiki/w/%E9%95%90 "镐")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-shovel.png?bb881)](https://zh.minecraft.wiki/w/%E9%94%B9 "锹")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_fishing-rod.png?d4afc)](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓")[![](https://zh.minecraft.wiki/images/ItemSprite_hoe.png?ae57b)](https://zh.minecraft.wiki/w/%E9%94%84 "锄")[![](https://zh.minecraft.wiki/images/ItemSprite_shears.png?a7b9e)](https://zh.minecraft.wiki/w/%E5%89%AA%E5%88%80 "剪刀")[![](https://zh.minecraft.wiki/images/ItemSprite_flint-and-steel.png?536b8)](https://zh.minecraft.wiki/w/%E6%89%93%E7%81%AB%E7%9F%B3 "打火石")[![](https://zh.minecraft.wiki/images/ItemSprite_carrot-on-a-stick.png?db776)](https://zh.minecraft.wiki/w/%E8%83%A1%E8%90%9D%E5%8D%9C%E9%92%93%E7%AB%BF "胡萝卜钓竿")[![](https://zh.minecraft.wiki/images/ItemSprite_shield.png?64fc2)](https://zh.minecraft.wiki/w/%E7%9B%BE%E7%89%8C "盾牌")[![](https://zh.minecraft.wiki/images/ItemSprite_elytra.png?2388a)](https://zh.minecraft.wiki/w/%E9%9E%98%E7%BF%85 "鞘翅")[![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟")[![](https://zh.minecraft.wiki/images/ItemSprite_crossbow.png?36e66)](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩")[![](https://zh.minecraft.wiki/images/ItemSprite_warped-fungus-on-a-stick.png?c1bcb)](https://zh.minecraft.wiki/w/%E8%AF%A1%E5%BC%82%E8%8F%8C%E9%92%93%E7%AB%BF "诡异菌钓竿")[![](https://zh.minecraft.wiki/images/ItemSprite_brush.png?96b85)](https://zh.minecraft.wiki/w/%E5%88%B7%E5%AD%90 "刷子")[![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [多重射击](https://zh.minecraft.wiki/w/%E5%A4%9A%E9%87%8D%E5%B0%84%E5%87%BB "多重射击") | I | 消耗一支箭以射出三只箭矢 | [![](https://zh.minecraft.wiki/images/ItemSprite_crossbow.png?36e66)](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩") |
| [穿透](https://zh.minecraft.wiki/w/%E7%A9%BF%E9%80%8F "穿透") | IV | 使箭矢穿过多个实体 | [![](https://zh.minecraft.wiki/images/ItemSprite_crossbow.png?36e66)](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩") |
| [力量](https://zh.minecraft.wiki/w/%E5%8A%9B%E9%87%8F%EF%BC%88%E9%AD%94%E5%92%92%EF%BC%89 "力量（魔咒）") | V | 增加弓箭伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓") |
| [弹射物保护](https://zh.minecraft.wiki/w/%E5%BC%B9%E5%B0%84%E7%89%A9%E4%BF%9D%E6%8A%A4 "弹射物保护") | IV | 减少弹射物伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [保护](https://zh.minecraft.wiki/w/%E4%BF%9D%E6%8A%A4 "保护") | IV | 减少大多数种类的伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [冲击](https://zh.minecraft.wiki/w/%E5%86%B2%E5%87%BB "冲击") | II | 增加弓箭的击退距离 | [![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓") |
| [快速装填](https://zh.minecraft.wiki/w/%E5%BF%AB%E9%80%9F%E8%A3%85%E5%A1%AB "快速装填") | III | 减少弩的填装时间 | [![](https://zh.minecraft.wiki/images/ItemSprite_crossbow.png?36e66)](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩") |
| [水下呼吸](https://zh.minecraft.wiki/w/%E6%B0%B4%E4%B8%8B%E5%91%BC%E5%90%B8%EF%BC%88%E9%AD%94%E5%92%92%EF%BC%89 "水下呼吸（魔咒）") | III | 延长水下呼吸时间 | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [激流](https://zh.minecraft.wiki/w/%E6%BF%80%E6%B5%81 "激流") | III | 将玩家向掷出三叉戟的方向发射，仅在水中或雨中生效 | [![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟") |
| [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利") | V | 增加近战攻击伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [精准采集](https://zh.minecraft.wiki/w/%E7%B2%BE%E5%87%86%E9%87%87%E9%9B%86 "精准采集") | I | 使部分被开采的方块掉落其本身 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-pickaxe.png?b166c)](https://zh.minecraft.wiki/w/%E9%95%90 "镐")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-shovel.png?bb881)](https://zh.minecraft.wiki/w/%E9%94%B9 "锹")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_hoe.png?ae57b)](https://zh.minecraft.wiki/w/%E9%94%84 "锄")[![](https://zh.minecraft.wiki/images/ItemSprite_shears.png?a7b9e)](https://zh.minecraft.wiki/w/%E5%89%AA%E5%88%80 "剪刀")\[仅 [基岩版](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88 "基岩版")\] |
| [亡灵杀手](https://zh.minecraft.wiki/w/%E4%BA%A1%E7%81%B5%E6%9D%80%E6%89%8B "亡灵杀手") | V | 对 [亡灵生物](https://zh.minecraft.wiki/w/%E4%BA%A1%E7%81%B5%E7%94%9F%E7%89%A9 "亡灵生物") 造成额外伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [灵魂疾行](https://zh.minecraft.wiki/w/%E7%81%B5%E9%AD%82%E7%96%BE%E8%A1%8C "灵魂疾行") | III | 增加玩家在 [灵魂沙](https://zh.minecraft.wiki/w/%E7%81%B5%E9%AD%82%E6%B2%99 "灵魂沙") 和 [灵魂土](https://zh.minecraft.wiki/w/%E7%81%B5%E9%AD%82%E5%9C%9F "灵魂土") 上的移动速度 | [![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲") |
| [横扫之刃](https://zh.minecraft.wiki/w/%E6%A8%AA%E6%89%AB%E4%B9%8B%E5%88%83 "横扫之刃")\[仅 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版")\] | III | 增加横扫攻击伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑") |
| [迅捷潜行](https://zh.minecraft.wiki/w/%E8%BF%85%E6%8D%B7%E6%BD%9C%E8%A1%8C "迅捷潜行") | III | 提高玩家 [潜行](https://zh.minecraft.wiki/w/%E6%BD%9C%E8%A1%8C "潜行")、 [爬行](https://zh.minecraft.wiki/w/%E7%88%AC%E8%A1%8C "爬行") 时的移动速度 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲") |
| [荆棘](https://zh.minecraft.wiki/w/%E8%8D%86%E6%A3%98 "荆棘") | III | 给予攻击者伤害 | [![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") |
| [耐久](https://zh.minecraft.wiki/w/%E8%80%90%E4%B9%85 "耐久") | III | 减少物品消耗的耐久 | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-pickaxe.png?b166c)](https://zh.minecraft.wiki/w/%E9%95%90 "镐")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-shovel.png?bb881)](https://zh.minecraft.wiki/w/%E9%94%B9 "锹")[![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧")[![](https://zh.minecraft.wiki/images/ItemSprite_fishing-rod.png?d4afc)](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿")[![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E7%9B%94%E7%94%B2 "盔甲")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑")[![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓")[![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟")[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳")[![](https://zh.minecraft.wiki/images/ItemSprite_hoe.png?ae57b)](https://zh.minecraft.wiki/w/%E9%94%84 "锄")[![](https://zh.minecraft.wiki/images/ItemSprite_crossbow.png?36e66)](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩")[![](https://zh.minecraft.wiki/images/ItemSprite_shears.png?a7b9e)](https://zh.minecraft.wiki/w/%E5%89%AA%E5%88%80 "剪刀")[![](https://zh.minecraft.wiki/images/ItemSprite_flint-and-steel.png?536b8)](https://zh.minecraft.wiki/w/%E6%89%93%E7%81%AB%E7%9F%B3 "打火石")[![](https://zh.minecraft.wiki/images/ItemSprite_carrot-on-a-stick.png?db776)](https://zh.minecraft.wiki/w/%E8%83%A1%E8%90%9D%E5%8D%9C%E9%92%93%E7%AB%BF "胡萝卜钓竿")[![](https://zh.minecraft.wiki/images/ItemSprite_shield.png?64fc2)](https://zh.minecraft.wiki/w/%E7%9B%BE%E7%89%8C "盾牌")[![](https://zh.minecraft.wiki/images/ItemSprite_elytra.png?2388a)](https://zh.minecraft.wiki/w/%E9%9E%98%E7%BF%85 "鞘翅")[![](https://zh.minecraft.wiki/images/ItemSprite_warped-fungus-on-a-stick.png?c1bcb)](https://zh.minecraft.wiki/w/%E8%AF%A1%E5%BC%82%E8%8F%8C%E9%92%93%E7%AB%BF "诡异菌钓竿")[![](https://zh.minecraft.wiki/images/ItemSprite_brush.png?96b85)](https://zh.minecraft.wiki/w/%E5%88%B7%E5%AD%90 "刷子")[![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤")[![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| [风爆](https://zh.minecraft.wiki/w/%E9%A3%8E%E7%88%86 "风爆") | III | 使重锤下落时击中目标后产生 [风爆](https://zh.minecraft.wiki/w/%E7%88%86%E7%82%B8#%E9%A3%8E%E7%88%86 "爆炸")，将攻击者向上弹起 | [![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤") |

魔咒概述

### 宝藏型魔咒\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=12&veaction=edit "编辑章节：宝藏型魔咒") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=12 "编辑章节的源代码： 宝藏型魔咒")\]

宝藏型魔咒是无法从附魔台等常见来源获取的魔咒。若要将这些魔咒应用到玩家预期的物品上，唯一的方式是获取拥有这些魔咒的物品，并使用铁砧来进行物品合并。不同的宝藏型魔咒有不同的获取方式：

[经验修补](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E4%BF%AE%E8%A1%A5 "经验修补")、 [冰霜行者](https://zh.minecraft.wiki/w/%E5%86%B0%E9%9C%9C%E8%A1%8C%E8%80%85 "冰霜行者")、 [绑定诅咒](https://zh.minecraft.wiki/w/%E7%BB%91%E5%AE%9A%E8%AF%85%E5%92%92 "绑定诅咒")、 [消失诅咒](https://zh.minecraft.wiki/w/%E6%B6%88%E5%A4%B1%E8%AF%85%E5%92%92 "消失诅咒")

- [交易](https://zh.minecraft.wiki/w/%E4%BA%A4%E6%98%93 "交易") 以获取具有这些魔咒的工具或附魔书。图书管理员提供的具有宝藏型魔咒的附魔书，相较于其会提供的其他附魔书，价格会增加一倍。
- [钓鱼](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC "钓鱼") 时获得的物品或附魔书有可能具有这些魔咒。
- 一部分 [箱子战利品](https://zh.minecraft.wiki/w/%E7%AE%B1%E5%AD%90%E6%88%98%E5%88%A9%E5%93%81 "箱子战利品") 会包含有概率出现这些魔咒的物品或附魔书。
- 在 [基岩版](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88 "基岩版") 中， [袭击](https://zh.minecraft.wiki/w/%E8%A2%AD%E5%87%BB "袭击") 中生成的 [掠夺者](https://zh.minecraft.wiki/w/%E6%8E%A0%E5%A4%BA%E8%80%85 "掠夺者") 和 [卫道士](https://zh.minecraft.wiki/w/%E5%8D%AB%E9%81%93%E5%A3%AB "卫道士") 有可能会额外掉落具有宝藏型魔咒的附魔书。

[灵魂疾行](https://zh.minecraft.wiki/w/%E7%81%B5%E9%AD%82%E7%96%BE%E8%A1%8C "灵魂疾行")

- 进行 [以物易物](https://zh.minecraft.wiki/w/%E4%BB%A5%E7%89%A9%E6%98%93%E7%89%A9 "以物易物") 有概率得到具有灵魂疾行的附魔书或铁靴子。
- 探索 [堡垒遗迹](https://zh.minecraft.wiki/w/%E5%A0%A1%E5%9E%92%E9%81%97%E8%BF%B9 "堡垒遗迹") 的战利品箱有概率找到灵魂疾行附魔书。

[迅捷潜行](https://zh.minecraft.wiki/w/%E8%BF%85%E6%8D%B7%E6%BD%9C%E8%A1%8C "迅捷潜行")

- 探索 [远古城市](https://zh.minecraft.wiki/w/%E8%BF%9C%E5%8F%A4%E5%9F%8E%E5%B8%82 "远古城市") 的战利品箱有概率找到具有迅捷潜行的附魔书。

[风爆](https://zh.minecraft.wiki/w/%E9%A3%8E%E7%88%86 "风爆")

- 解锁 [试炼密室](https://zh.minecraft.wiki/w/%E8%AF%95%E7%82%BC%E5%AF%86%E5%AE%A4 "试炼密室") 的不祥宝库有概率找到具有风爆的附魔书。

### 魔咒的适用性\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=13&veaction=edit "编辑章节：魔咒的适用性") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=13 "编辑章节的源代码： 魔咒的适用性")\]

参见： [不兼容魔咒](https://zh.minecraft.wiki/w/%E4%B8%8D%E5%85%BC%E5%AE%B9%E9%AD%94%E5%92%92 "不兼容魔咒")

以下表格列出了所有物品适用的魔咒。既可应用于手持物品又可应用于盔甲位物品的魔咒会同时出现在2个表格中。

#### 手持物品魔咒

| 魔咒（最高等级） | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-sword.png?687f2)](https://zh.minecraft.wiki/w/%E5%89%91 "剑") | [![](https://zh.minecraft.wiki/images/ItemSprite_axe.png?8b022)](https://zh.minecraft.wiki/w/%E6%96%A7 "斧") | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-pickaxe.png?b166c)](https://zh.minecraft.wiki/w/%E9%95%90 "镐")<br>[![](https://zh.minecraft.wiki/images/ItemSprite_iron-shovel.png?bb881)](https://zh.minecraft.wiki/w/%E9%94%B9 "锹")[![](https://zh.minecraft.wiki/images/ItemSprite_hoe.png?ae57b)](https://zh.minecraft.wiki/w/%E9%94%84 "锄") | [![](https://zh.minecraft.wiki/images/ItemSprite_shears.png?a7b9e)](https://zh.minecraft.wiki/w/%E5%89%AA%E5%88%80 "剪刀") | [![](https://zh.minecraft.wiki/images/ItemSprite_bow.png?b2413)](https://zh.minecraft.wiki/w/%E5%BC%93 "弓") | [![](https://zh.minecraft.wiki/images/ItemSprite_fishing-rod.png?d4afc)](https://zh.minecraft.wiki/w/%E9%92%93%E9%B1%BC%E7%AB%BF "钓鱼竿") | [![](https://zh.minecraft.wiki/images/ItemSprite_flint-and-steel.png?536b8)](https://zh.minecraft.wiki/w/%E6%89%93%E7%81%AB%E7%9F%B3 "打火石")[![](https://zh.minecraft.wiki/images/ItemSprite_carrot-on-a-stick.png?db776)](https://zh.minecraft.wiki/w/%E8%83%A1%E8%90%9D%E5%8D%9C%E9%92%93%E7%AB%BF "胡萝卜钓竿")<br>[![](https://zh.minecraft.wiki/images/ItemSprite_shield.png?64fc2)](https://zh.minecraft.wiki/w/%E7%9B%BE%E7%89%8C "盾牌")[![](https://zh.minecraft.wiki/images/ItemSprite_warped-fungus-on-a-stick.png?c1bcb)](https://zh.minecraft.wiki/w/%E8%AF%A1%E5%BC%82%E8%8F%8C%E9%92%93%E7%AB%BF "诡异菌钓竿")[![](https://zh.minecraft.wiki/images/ItemSprite_brush.png?96b85)](https://zh.minecraft.wiki/w/%E5%88%B7%E5%AD%90 "刷子") | [![](https://zh.minecraft.wiki/images/ItemSprite_trident.png?7019e)](https://zh.minecraft.wiki/w/%E4%B8%89%E5%8F%89%E6%88%9F "三叉戟") | [![](https://zh.minecraft.wiki/images/ItemSprite_crossbow.png?36e66)](https://zh.minecraft.wiki/w/%E5%BC%A9 "弩") | [![](https://zh.minecraft.wiki/images/ItemSprite_compass.png?d0ce5)](https://zh.minecraft.wiki/w/%E6%8C%87%E5%8D%97%E9%92%88 "指南针")<br>[![](https://zh.minecraft.wiki/images/ItemSprite_recovery-compass.png?90905)](https://zh.minecraft.wiki/w/%E8%BF%BD%E6%BA%AF%E6%8C%87%E9%92%88 "追溯指针")\[仅 [基岩版](https://zh.minecraft.wiki/w/%E5%9F%BA%E5%B2%A9%E7%89%88 "基岩版")\] | [![](https://zh.minecraft.wiki/images/ItemSprite_mace.png?f3c9a)](https://zh.minecraft.wiki/w/%E9%87%8D%E9%94%A4 "重锤") | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-spear.png?9354e)](https://zh.minecraft.wiki/w/%E7%9F%9B "矛")\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| [节肢杀手](https://zh.minecraft.wiki/w/%E8%8A%82%E8%82%A2%E6%9D%80%E6%89%8B "节肢杀手")（V） | ✔ | ✔ |  |  |  |  |  |  |  |  | ✔ | ✔ |
| [破甲](https://zh.minecraft.wiki/w/%E7%A0%B4%E7%94%B2 "破甲")（IV） |  |  |  |  |  |  |  |  |  |  | ✔ |  |
| [引雷](https://zh.minecraft.wiki/w/%E5%BC%95%E9%9B%B7 "引雷")（I） |  |  |  |  |  |  |  | ✔ |  |  |  |  |
| [消失诅咒](https://zh.minecraft.wiki/w/%E6%B6%88%E5%A4%B1%E8%AF%85%E5%92%92 "消失诅咒")（I） | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |
| [致密](https://zh.minecraft.wiki/w/%E8%87%B4%E5%AF%86 "致密")（V） |  |  |  |  |  |  |  |  |  |  | ✔ |  |
| [效率](https://zh.minecraft.wiki/w/%E6%95%88%E7%8E%87 "效率")（V） |  | ✔ | ✔ | ✔ |  |  |  |  |  |  |  |  |
| [火焰附加](https://zh.minecraft.wiki/w/%E7%81%AB%E7%84%B0%E9%99%84%E5%8A%A0 "火焰附加")（II） | ✔ |  |  |  |  |  |  |  |  |  | ✔ | ✔ |
| [火矢](https://zh.minecraft.wiki/w/%E7%81%AB%E7%9F%A2 "火矢")（I） |  |  |  |  | ✔ |  |  |  |  |  |  |  |
| [时运](https://zh.minecraft.wiki/w/%E6%97%B6%E8%BF%90 "时运")（III） |  | ✔ | ✔ |  |  |  |  |  |  |  |  |  |
| [穿刺](https://zh.minecraft.wiki/w/%E7%A9%BF%E5%88%BA "穿刺")（V） |  |  |  |  |  |  |  | ✔ |  |  |  |  |
| [无限](https://zh.minecraft.wiki/w/%E6%97%A0%E9%99%90 "无限")（I） |  |  |  |  | ✔ |  |  |  |  |  |  |  |
| [击退](https://zh.minecraft.wiki/w/%E5%87%BB%E9%80%80 "击退")（II） | ✔ |  |  |  |  |  |  |  |  |  |  | ✔ |
| [抢夺](https://zh.minecraft.wiki/w/%E6%8A%A2%E5%A4%BA "抢夺")（III） | ✔ |  |  |  |  |  |  |  |  |  |  | ✔ |
| [忠诚](https://zh.minecraft.wiki/w/%E5%BF%A0%E8%AF%9A "忠诚")（III） |  |  |  |  |  |  |  | ✔ |  |  |  |  |
| [海之眷顾](https://zh.minecraft.wiki/w/%E6%B5%B7%E4%B9%8B%E7%9C%B7%E9%A1%BE "海之眷顾")（III） |  |  |  |  |  | ✔ |  |  |  |  |  |  |
| [突进](https://zh.minecraft.wiki/w/%E7%AA%81%E8%BF%9B "突进")（III）\[新增： [JE 1.21.11](https://zh.minecraft.wiki/w/Java%E7%89%881.21.11 "Java版1.21.11")\] |  |  |  |  |  |  |  |  |  |  |  | ✔ |
| [饵钓](https://zh.minecraft.wiki/w/%E9%A5%B5%E9%92%93 "饵钓")（III） |  |  |  |  |  | ✔ |  |  |  |  |  |  |
| [经验修补](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E4%BF%AE%E8%A1%A5 "经验修补")（I） | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |  | ✔ | ✔ |
| [多重射击](https://zh.minecraft.wiki/w/%E5%A4%9A%E9%87%8D%E5%B0%84%E5%87%BB "多重射击")（I） |  |  |  |  |  |  |  |  | ✔ |  |  |  |
| [穿透](https://zh.minecraft.wiki/w/%E7%A9%BF%E9%80%8F "穿透")（IV） |  |  |  |  |  |  |  |  | ✔ |  |  |  |
| [力量](https://zh.minecraft.wiki/w/%E5%8A%9B%E9%87%8F%EF%BC%88%E9%AD%94%E5%92%92%EF%BC%89 "力量（魔咒）")（V） |  |  |  |  | ✔ |  |  |  |  |  |  |  |
| [冲击](https://zh.minecraft.wiki/w/%E5%86%B2%E5%87%BB "冲击")（II） |  |  |  |  | ✔ |  |  |  |  |  |  |  |
| [快速装填](https://zh.minecraft.wiki/w/%E5%BF%AB%E9%80%9F%E8%A3%85%E5%A1%AB "快速装填")（III） |  |  |  |  |  |  |  |  | ✔ |  |  |  |
| [激流](https://zh.minecraft.wiki/w/%E6%BF%80%E6%B5%81 "激流")（III） |  |  |  |  |  |  |  | ✔ |  |  |  |  |
| [锋利](https://zh.minecraft.wiki/w/%E9%94%8B%E5%88%A9 "锋利")（V） | ✔ | ✔ |  |  |  |  |  |  |  |  |  | ✔ |
| [精准采集](https://zh.minecraft.wiki/w/%E7%B2%BE%E5%87%86%E9%87%87%E9%9B%86 "精准采集")（I） |  | ✔ | ✔ |  |  |  |  |  |  |  |  |  |
| [亡灵杀手](https://zh.minecraft.wiki/w/%E4%BA%A1%E7%81%B5%E6%9D%80%E6%89%8B "亡灵杀手")（V） | ✔ | ✔ |  |  |  |  |  |  |  |  | ✔ | ✔ |
| [横扫之刃](https://zh.minecraft.wiki/w/%E6%A8%AA%E6%89%AB%E4%B9%8B%E5%88%83 "横扫之刃")（III）\[仅 [Java版](https://zh.minecraft.wiki/w/Java%E7%89%88 "Java版")\] | ✔ |  |  |  |  |  |  |  |  |  |  |  |
| [耐久](https://zh.minecraft.wiki/w/%E8%80%90%E4%B9%85 "耐久")（III） | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |  | ✔ | ✔ |
| [风爆](https://zh.minecraft.wiki/w/%E9%A3%8E%E7%88%86 "风爆")（III） |  |  |  |  |  |  |  |  |  |  | ✔ |  |

#### 盔甲位物品魔咒\[ [编辑](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?section=15&veaction=edit "编辑章节：盔甲位物品魔咒") \| [编辑源代码](https://zh.minecraft.wiki/w/%E9%AD%94%E5%92%92?action=edit&section=15 "编辑章节的源代码： 盔甲位物品魔咒")\]

| 魔咒（最高等级） | [![](https://zh.minecraft.wiki/images/ItemSprite_helmet.png?c633d)](https://zh.minecraft.wiki/w/%E5%A4%B4%E7%9B%94 "头盔")<br>[![](https://zh.minecraft.wiki/images/ItemSprite_turtle-helmet.png?c8919)](https://zh.minecraft.wiki/w/%E6%B5%B7%E9%BE%9F%E5%A3%B3 "海龟壳") | [![](https://zh.minecraft.wiki/images/ItemSprite_chestplate.png?a1eb4)](https://zh.minecraft.wiki/w/%E8%83%B8%E7%94%B2 "胸甲") | [![](https://zh.minecraft.wiki/images/ItemSprite_iron-leggings.png?e19b2)](https://zh.minecraft.wiki/w/%E6%8A%A4%E8%85%BF "护腿") | [![](https://zh.minecraft.wiki/images/ItemSprite_boots.png?b89b2)](https://zh.minecraft.wiki/w/%E9%9D%B4%E5%AD%90 "靴子") | [![](https://zh.minecraft.wiki/images/ItemSprite_elytra.png?2388a)](https://zh.minecraft.wiki/w/%E9%9E%98%E7%BF%85 "鞘翅") | [![](https://zh.minecraft.wiki/images/BlockSprite_carved-pumpkin.png?3db59)](https://zh.minecraft.wiki/w/%E5%8D%97%E7%93%9C "南瓜")<br>[![](https://zh.minecraft.wiki/images/BlockSprite_all-heads.png?dc1e4)](https://zh.minecraft.wiki/w/%E7%94%9F%E7%89%A9%E5%A4%B4%E9%A2%85 "生物头颅") |
| --- | --- | --- | --- | --- | --- | --- |
| [水下速掘](https://zh.minecraft.wiki/w/%E6%B0%B4%E4%B8%8B%E9%80%9F%E6%8E%98 "水下速掘")（I） | ✔ |  |  |  |  |  |
| [爆炸保护](https://zh.minecraft.wiki/w/%E7%88%86%E7%82%B8%E4%BF%9D%E6%8A%A4 "爆炸保护")（IV） | ✔ | ✔ | ✔ | ✔ |  |  |
| [绑定诅咒](https://zh.minecraft.wiki/w/%E7%BB%91%E5%AE%9A%E8%AF%85%E5%92%92 "绑定诅咒")（I） | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |
| [消失诅咒](https://zh.minecraft.wiki/w/%E6%B6%88%E5%A4%B1%E8%AF%85%E5%92%92 "消失诅咒")（I） | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |
| [深海探索者](https://zh.minecraft.wiki/w/%E6%B7%B1%E6%B5%B7%E6%8E%A2%E7%B4%A2%E8%80%85 "深海探索者")（III） |  |  |  | ✔ |  |  |
| [摔落缓冲](https://zh.minecraft.wiki/w/%E6%91%94%E8%90%BD%E7%BC%93%E5%86%B2 "摔落缓冲")（IV） |  |  |  | ✔ |  |  |
| [火焰保护](https://zh.minecraft.wiki/w/%E7%81%AB%E7%84%B0%E4%BF%9D%E6%8A%A4 "火焰保护")（IV） | ✔ | ✔ | ✔ | ✔ |  |  |
| [冰霜行者](https://zh.minecraft.wiki/w/%E5%86%B0%E9%9C%9C%E8%A1%8C%E8%80%85 "冰霜行者")（II） |  |  |  | ✔ |  |  |
| [经验修补](https://zh.minecraft.wiki/w/%E7%BB%8F%E9%AA%8C%E4%BF%AE%E8%A1%A5 "经验修补")（I） | ✔ | ✔ | ✔ | ✔ | ✔ |  |
| [弹射物保护](https://zh.minecraft.wiki/w/%E5%BC%B9%E5%B0%84%E7%89%A9%E4%BF%9D%E6%8A%A4 "弹射物保护")（IV） | ✔ | ✔ | ✔ | ✔ |  |  |
| [保护](https://zh.minecraft.wiki/w/%E4%BF%9D%E6%8A%A4 "保护")（IV） | ✔ | ✔ | ✔ | ✔ |  |  |
| [水下呼吸](https://zh.minecraft.wiki/w/%E6%B0%B4%E4%B8%8B%E5%91%BC%E5%90%B8%EF%BC%88%E9%AD%94%E5%92%92%EF%BC%89 "水下呼吸（魔咒）")（III） | ✔ |  |  |  |  |  |
| [灵魂疾行](https://zh.minecraft.wiki/w/%E7%81%B5%E9%AD%82%E7%96%BE%E8%A1%8C "灵魂疾行")（III） |  |  |  | ✔ |  |  |
| [迅捷潜行](https://zh.minecraft.wiki/w/%E8%BF%85%E6%8D%B7%E6%BD%9C%E8%A1%8C "迅捷潜行")（III） |  |  | ✔ |  |  |  |
| [荆棘](https://zh.minecraft.wiki/w/%E8%8D%86%E6%A3%98 "荆棘")（III） | ✔ | ✔ | ✔ | ✔ |  |  |
| [耐久](https://zh.minecraft.wiki/w/%E8%80%90%E4%B9%85 "耐久")（III） | ✔ | ✔ | ✔ | ✔ | ✔ |  |

