# 更新日志 / Changelog

## 1.1.4

- 加入对新版阿秋模组核心（1.1.0）的适配：游戏内输入 `/wiki 模组名称`，聊天栏会给出打开对应 Wiki 的选项，可以选在线 Wiki 或本地 Wiki。本地没有缓存时，本地 Wiki 显示「[本地Wiki未缓存]」。

---

- Updated to the new Arqiu Core (1.1.0): typing `/wiki <mod name>` in game posts a chat message that opens this mod's wiki, online or the local copy. If the wiki isn't cached yet, the local option shows "[本地Wiki未缓存]" (local wiki not cached).

## 1.1.3

- 优化通用模组逻辑，转而使用通用库（阿秋模组核心 Arqiu Core，已内嵌进 jar，无需另装）而非重复代码。

---

- Common features now come from a shared library (Arqiu Core, bundled inside the jar — no separate install needed) instead of duplicated code.

## 1.1.2

- 金源自动附魔机的输出槽会淡淡地显示预计得到的物品，鼠标移上去能看到它的附魔
- 修复 26.1.2 / 26.3 中贴上虹彩印记后覆层还是看不见的问题（覆层被画到了世界原点）

---

- The Origold Mech Enchanter now shows a faded preview of the result in its output slot; hover it to see the enchantments
- Fixed the rainbow mark overlay still being invisible after applying it (26.1.2 / 26.3); it was being drawn at the world origin instead of on the machine

## 1.1.1

- 风驱金源能量发生器可以用任意木板合成（之前只认橡木木板）
- 水驱金源能量发生器每秒产能从 2u 提高到 3u
- 获得第一个金锭时解锁本模组的全部配方，可以在工作台的配方书里找到
- 修复 26.1.2 / 26.3 中金源粉碎机、筛洗机和伐木模块不会把产物送进顶上容器的问题
- 修复 26.1.2 / 26.3 中贴上虹彩印记后看不见覆层的问题
- 无线物流管道从容器取物品时，会跳过终点收不下的格子，不再因为第一格送不出去就整根堵住
- 修复金源放置器用镐挖掘不掉落的问题
- 金源火力发电机改为和熔炉一样，只有在烧燃料时才发光
- 金源销毁站配方里的漏斗改成空桶，不再和金源超级漏斗的配方重复
- 修复多人游戏中打开金源圆锯刃槽等机器界面时，偶尔因“网络协议错误”被踢出的问题
- 修复用金源附魔机祛魔后的装备不能再用附魔台附魔的问题
- 金源附魔机拆多附魔的附魔书时，改为从最上面的附魔开始拆
- 修复 26.1.2 中金源放置器的投影方块看不见的问题
- 修复 26.1.2 / 26.3 中金源放置器和金源自动附魔机顶上的浮空展品发黑的问题

---

- The Wind Origold Energia Generator can be crafted with any planks (it used to accept only oak planks)
- The Water Origold Energia Generator now makes 3u OGE per second instead of 2u
- All recipes of this mod unlock when you first get a gold ingot, and show up in the crafting table's recipe book
- Fixed the Origold Pulverizer, Sifter and Logger not putting their output into the container on top (26.1.2 / 26.3)
- Fixed the Rainbow Mark overlay being invisible after applying it (26.1.2 / 26.3)
- Wireless logistics pipes now skip slots their destination can't accept, instead of getting stuck on the first slot
- Fixed the Origold Placer not dropping when mined with a pickaxe
- The Fire Origold Energia Generator now only glows while burning fuel, like a furnace
- The Origold Voiding Station recipe now uses a bucket instead of a hopper, so it no longer clashes with the Origold Hyperhopper
- Fixed players sometimes getting kicked with a network protocol error when opening the Origold Sawblade Mount or other machine screens in multiplayer
- Fixed gear disenchanted in the Origold Mech Enchanter not being enchantable at an enchanting table again
- The Origold Mech Enchanter now splits multi-enchantment books starting from the top enchantment
- Fixed the Origold Placer's projected blocks being invisible (26.1.2)
- Fixed the floating display on the Origold Placer and Mech Enchanter rendering dark (26.1.2 / 26.3)

## 1.1.0

- 加入金源齿轮：1 个魔金之核 + 8 个铁栅栏 / 任意铜栅栏合成 8 个
- 所有金源机器的配方中，魔金之核改为金源齿轮
- 风驱金源能量发生器新增配方：中间的羊毛可换成皮革
- 修正风驱金源能量发生器的提示文本
- 金源齿轮加上废话提示
- 金源蓄能电容的金块改为轻质测重压力板；火驱金源能量发生器的铁块改为重质测重压力板；魔驱金源能量发生器的钻石块改为钻石
- 沙砾、黏土、黑曜石发生器改为逐级升级：黏土发生器中间放沙砾发生器，黑曜石发生器中间放黏土发生器

---

- Added the Origold Gear: 1 Magigold Core + 8 iron bars / any copper bars makes 8
- All Origold machine recipes now use the Origold Gear instead of the Magigold Core
- The Wind Origold Energia Generator can now also be crafted with leather in place of the wool
- Fixed the Wind Origold Energia Generator's flavor text
- Added a flavor line to the Origold Gear
- Recipe changes: the Origold Energia Capacitor uses light weighted pressure plates instead of gold blocks, the Fire Origold Energia Generator uses heavy weighted pressure plates instead of iron blocks, and the Magic Origold Energia Generator uses diamonds instead of diamond blocks
- The gravel, clay and obsidian generators now upgrade in order: the clay generator takes a gravel generator in the middle, and the obsidian generator takes a clay generator

## 1.0.2

- 优化模组性能表现和双语适配
- 修复一些显示问题与金源圆锯刃槽伤害问题（26.1.2 / 26.3）
- 修复金源自动合成机中物品合成配方的问题
- 开源发布：许可证定为 LGPL-3.0（代码）与 CC BY-NC-SA 4.0（素材）

---

- Better performance, and bilingual (Chinese / English) mod-list name, search and description
- Fixed some display issues and the Origold Sawblade Mount's damage (26.1.2 / 26.3)
- Fixed recipe handling in the Mech Crafter
- Open-sourced under LGPL-3.0 (code) and CC BY-NC-SA 4.0 (assets)

## 1.0.1

- 修复了挂机志愿者的数据存储问题，现在数据相同的挂机志愿者可以正常堆叠

---

- Fixed the Volunteer Watcher's data storage; identical ones now stack properly

## 1.0.0

- 加入所有机器
- 加入两种无线系统

---

- Added all the machines
- Added the two wireless systems
