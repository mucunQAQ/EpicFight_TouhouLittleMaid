# 验证清单

## 构建配置验证
- [ ] `gradle.properties` 中 `minecraft_version` 更新为 `1.21.1`
- [ ] `gradle.properties` 中 NeoForge 版本配置正确（`21.1.x`）
- [ ] `gradle.properties` 中映射版本更新为 1.21.1 对应的 parchment 版本
- [ ] `build.gradle` 使用 NeoGradle/ModDevGradle 插件（`net.neoforged.moddev`）
- [ ] `build.gradle` 中 Java toolchain 版本为 21
- [ ] `build.gradle` 中依赖声明格式正确（无 `fg.deobf()`）
- [ ] `settings.gradle` 包含 NeoForge Maven 仓库

## 资源文件验证
- [ ] `mods.toml` 已重命名为 `neoforge.mods.toml`
- [ ] `neoforge.mods.toml` 使用 `type="required"` / `type="optional"` 替代 `mandatory`
- [ ] `neoforge.mods.toml` 中 `forge` 依赖已改为 `neoforge`
- [ ] `pack.mcmeta` 中 `pack_format` 更新为 34
- [ ] `ef_tlm.mixins.json` 中 `compatibilityLevel` 更新为 `JAVA_21`

## Java 源代码验证
- [ ] 所有 Java 文件中无 `net.minecraftforge.*` 导入（已全部替换为 `net.neoforged.*`）
- [ ] 主类 `EFTLM.java` 使用构造函数注入 `IEventBus`
- [ ] 所有 `@Mod.EventBusSubscriber` 已替换为 `@EventBusSubscriber`
- [ ] 所有 `Bus.FORGE` 已替换为 `Bus.GAME`
- [ ] 所有 `MinecraftForge.EVENT_BUS` 已替换为 `NeoForge.EVENT_BUS`
- [ ] 所有 `@SubscribeEvent` 导入来自 `net.neoforged.bus.api`
- [ ] 所有 `DeferredRegister` 使用 NeoForge API
- [ ] 网络系统已迁移到 NeoForge 新网络 API
- [ ] 所有 `Dist`、`OnlyIn` 等注解导入来自 `net.neoforged.api.distmarker`
- [ ] 所有事件类导入来自 `net.neoforged.neoforge.event`
- [ ] 所有 `FMLCommonSetupEvent`、`FMLClientSetupEvent` 等生命周期事件导入正确
- [ ] 自定义事件基类继承自 NeoForge 的 `Event` 类
- [ ] `@Cancelable` 注解来自 `net.neoforged.bus.api`

## 依赖兼容性验证
- [ ] libs/ 中本地 jar 依赖声明格式正确
- [ ] CurseForge/Modrinth 远程依赖版本更新为 1.21.1 NeoForge 对应版本
- [ ] EpicFight 依赖版本更新为 1.21.1 NeoForge 版本
- [ ] TouhouLittleMaid 依赖版本更新为 1.21.1 NeoForge 版本

## 编译验证
- [ ] 执行 `./gradlew build` 成功编译，无错误
- [ ] 生成的 jar 文件存在于 `build/libs/` 目录
- [ ] jar 文件中包含正确的 `neoforge.mods.toml`

## 功能逻辑验证
- [ ] 原有功能逻辑保持不变（仅包名和 API 适配性修改）
- [ ] 事件注册和触发逻辑正确
- [ ] 物品、菜单、创意标签注册逻辑正确
- [ ] 网络包发送和接收逻辑正确
- [ ] Mixin 配置和注入逻辑正确
