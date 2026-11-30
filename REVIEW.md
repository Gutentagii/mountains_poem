# 《峰恋辞》项目审查

审查日期为 2026-11-23，基准提交为 `8321569`，模组版本为 1.6.3。验证环境使用 Minecraft 1.20.1、Forge 47.4.20 和 Java 17 工具链。

## 验证结果

- `gradlew build` 成功生成发布 JAR。
- `runGameTestServer` 在临时目录中完成启动和退出。GameTest 用例数为 0。启动时有 29 个配方解析失败，其中 18 个来自本模组，11 个来自农夫乐事联动。
- 发布 JAR 中的 1,421 个 `data/` 文件与开发服务端加载的资源逐字节一致。Java 交互问题通过源码及 Java、Forge 字节码核对。客户端交互和发布 JAR 独立启动仍待实机验证。

本地启动日志位于 `build/review-smoke-1a6e32ce/gametest-gradle.log`。

## P1

- **尚付清理绑定鸡时可能让服务端崩溃。** 尚付更换绑定的鸡后，冷却表可保留多个条目。`aiStep` 遍历 `HashMap` 时直接删除失效条目，迭代器继续读取下一项就会抛出 `ConcurrentModificationException`。Forge 默认会将实体更新中的异常作为崩溃处理。清理可使用迭代器自身的删除方法。 [清理逻辑](src/main/java/com/xiris/mountainspoem/entity/ChangfuChickenPlainsEntity.java#L411)
- **Neptune 待从 `build.gradle` 移除。** 唯一的 Java 调用是 `BuoyancyMobEffect` 中的 `Timeout.create`。发布 JAR 未内置 Neptune，`mods.toml` 也未声明该库，缺少 Neptune 时浮力的入水分支会抛出 `NoClassDefFoundError`。先用服务端 tick 逻辑替换延迟上浮调用，再移除 `maven.modrinth:neptune:3.4.1`。完成后验证干净构建，以及客户端和独立服务端在未安装 Neptune 时的浮力效果。 [Gradle 依赖](build.gradle#L175) · [浮力调用](src/main/java/com/xiris/mountainspoem/potion/BuoyancyMobEffect.java#L20) · [发布依赖声明](src/main/resources/META-INF/mods.toml#L53)
- **Forge 兼容范围包含无法加载模组的版本。** 元数据接受 Forge 47.3.3，发布 JAR 初始化冥之地传送门时会调用该版本缺少的 `ResourceLocation.fromNamespaceAndPath`。改用受支持版本共有的 API，或将最低版本设为实测可用的版本。 [版本范围](gradle.properties#L24) · [传送门初始化](src/main/java/com/xiris/mountainspoem/block/TheUnderPortalBlock.java#L33)
- **右键采集先替换方块，随后因缺少掉落参数失败。** 蕴藏荣草块茎的泥土和硕果累累的沙棠树叶都在替换方块后构造 `BLOCK` 掉落上下文。缺少必填的 `TOOL` 会抛出异常，原方块已被替换且掉落物尚未生成。生成掉落时应使用原方块状态和交互手中的物品。 [荣草采集](src/main/java/com/xiris/mountainspoem/event/ServerEvents.java#L162) · [沙棠采集](src/main/java/com/xiris/mountainspoem/event/ServerEvents.java#L201)
- **失效的材料标签让祭祀台和南山神卷轴的配方无法匹配。** 必需的物品 ID 中包含已无注册的 `flashing_fur` 等条目，服务端因此跳过整个标签，连有效材料也无法参与匹配。 [祭祀台材料](src/main/resources/data/mountains_poem/tags/items/sacrificial_table_recipe_2.json#L8) · [南山神卷轴材料](src/main/resources/data/mountains_poem/tags/items/south_mountains_god_symbol_item.json#L7)

## P2

- **青铜噬兽驯服后仍可能攻击主人，重载也可能丢失归属。** 驯服只清除当时的攻击目标，索敌规则仍允许选择主人。读取存档时，主人离线或在其他维度会使当前维度的玩家查询返回 `null`，下次保存时原有的主人 UUID 就会丢失。 [索敌目标](src/main/java/com/xiris/mountainspoem/entity/BronzeDevourerEntity.java#L112) · [归属存档](src/main/java/com/xiris/mountainspoem/entity/BronzeDevourerEntity.java#L186) · [驯服分支](src/main/java/com/xiris/mountainspoem/entity/BronzeDevourerEntity.java#L381)
- **主手拿死亡玉佩时，普通方块交互可能被拦截。** 右键事件固定检查主手，未找到门框时仍取消事件，普通箱子和副手的方块交互也会受影响。 [交互手判断](src/main/java/com/xiris/mountainspoem/event/ServerEvents.java#L84) · [玉佩分支](src/main/java/com/xiris/mountainspoem/event/ServerEvents.java#L113)
- **水马每 tick 清除来自外部的伤害抗性。** 无装备或仅装鞍的水马会清掉抗性药水、信标或其他模组提供的同类效果。 [装备效果更新](src/main/java/com/xiris/mountainspoem/procedures/HuHorseDangShiTiGengXinKeShiProcedure.java#L84)
- **安眠效果会把怪物的攻击目标设为它自己。** 白天分支点燃怪物后，将同一个怪物对象传给 `setTarget`，覆盖原有的攻击目标。 [安眠效果](src/main/java/com/xiris/mountainspoem/potion/SleepPeacefullyMobEffect.java#L45)
- **三种自定义配方序列化器未接入 Mod 事件总线。** 服务端因类型未知跳过了蘸酱、造纸和晾晒的九个配方，JEI 因此无法从配方管理器读取这些条目。 [序列化器定义](src/main/java/com/xiris/mountainspoem/init/MountainsPoemModRecipeTypes.java#L13) · [模组注册入口](src/main/java/com/xiris/mountainspoem/MountainsPoemMod.java#L18)
- **原版下界的群系注入在启动时失败。** 原版下界群系预设位于 `Either` 的右分支，调用 `left().orElseThrow()` 会抛出 `NoSuchElementException`，古战场和冥石丘陵因此未加入原版下界。代码还用开发环境的字段名反射读取群系参数和生成器，发布环境的字段名会变化。 [下界群系注入](src/main/java/com/xiris/mountainspoem/init/MountainsPoemModBiomes.java#L122) · [反射字段定义](src/main/java/com/xiris/mountainspoem/init/MountainsPoemModBiomes.java#L35)
- **玉石房屋的生成群系标签引用自身。** 标签的唯一条目是自身，服务端拒绝加载，结构没有可用的生成群系。 [群系标签](src/main/resources/data/mountains_poem/tags/worldgen/biome/has_structure/yan_house_jade.json#L4) · [结构定义](src/main/resources/data/mountains_poem/worldgen/structure/yan_house_jade.json#L13)
- **橿木压力板的配方和掉落表被忽略。** 两个资源文件名都含空格，游戏拒绝加载这两个路径。 [配方](src/main/resources/data/mountains_poem/recipes/jiang_%20pressure_plate_recipe.json) · [掉落表](src/main/resources/data/mountains_poem/loot_tables/blocks/jiang_%20pressure_plate.json)
- **农夫乐事联动配方缺少加载条件。** 未安装农夫乐事时，服务端仍尝试加载 11 个联动配方，随后因 `farmersdelight:cooking` 和 `farmersdelight:cutting` 未注册而跳过。 [烹饪配方示例](src/main/resources/data/farmersdelight/recipes/cooking/cooked_rice.json#L2) · [切配配方示例](src/main/resources/data/farmersdelight/recipes/cutting/garlic_cloves.json#L2)

## P3

- **直接吃肉酱会让饥饿值超过正常上限。** 代码通过 `FoodData` setter 直接加 5 饥饿值和 3 饱和度，满饥饿时右键仍能把内部饥饿值从 20 加到 25。 [肉酱食用分支](src/main/java/com/xiris/mountainspoem/block/CopperDouWithSauceBlock.java#L110)
- **瘟疫之戟的第一人称手部动画重置会提前退出。** 反射从 `Minecraft` 查找 `itemInHandRenderer`，字段实际位于 `GameRenderer`。查找失败后异常被捕获，重置代码无法执行。 [手部动画逻辑](src/main/java/com/xiris/mountainspoem/init/ItemAnimationFactory.java#L16)
