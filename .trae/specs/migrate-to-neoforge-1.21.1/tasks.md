# Tasks

## Task 1: 更新构建配置文件
- [ ] 1.1: 更新 `gradle.properties` — 修改 `minecraft_version=1.21.1`，`neoforge_version=21.1.125`（或最新稳定版），更新 `mapping_version` 为 1.21.1 对应的 parchment 版本，更新 Java 版本范围为 21，更新 `minecraft_version_range`、`neoforge_version_range`、`loader_version_range`
- [ ] 1.2: 重写 `build.gradle` — 将 ForgeGradle 插件替换为 NeoGradle/ModDevGradle 插件（`net.neoforged.moddev`），配置 `neoForge` 块替换 `minecraft` 块，更新 Java toolchain 到 21，更新依赖声明格式（移除 `fg.deobf()`，使用 NeoForge 的依赖方式），保留 libs/ 中本地 jar 的 flatDir 依赖声明
- [ ] 1.3: 更新 `settings.gradle` — 添加 NeoForge Maven 仓库
- [ ] 1.4: 更新 `gradle/wrapper/gradle-wrapper.properties` — 确保 Gradle 版本兼容 NeoGradle（至少 Gradle 8.8+）

## Task 2: 更新资源文件配置
- [ ] 2.1: 将 `src/main/resources/META-INF/mods.toml` 重命名为 `neoforge.mods.toml` 并更新格式 — `mandatory=true` → `type="required"`，`mandatory=false` → `type="optional"`，更新 `loaderVersion` 为 `[1,)`，更新 `forge` 依赖为 `neoforge`，更新版本范围
- [ ] 2.2: 更新 `src/main/resources/pack.mcmeta` — `pack_format` 从 15 更新为 34
- [ ] 2.3: 更新 `src/main/resources/ef_tlm.mixins.json` — `compatibilityLevel` 从 `JAVA_17` 更新为 `JAVA_21`

## Task 3: 迁移主入口类 (EFTLM.java)
- [ ] 3.1: 更新 `@Mod` 注解导入从 `net.minecraftforge.fml.common.Mod` → `net.neoforged.fml.common.Mod`
- [ ] 3.2: 将构造函数改为接收 `IEventBus modBus` 参数（构造函数注入），移除 `FMLJavaModLoadingContext.get().getModEventBus()` 调用
- [ ] 3.3: 更新所有 `net.minecraftforge.*` 导入为 `net.neoforged.neoforge.*` 或 `net.neoforged.bus.api.*`
- [ ] 3.4: 将 `MinecraftForge.EVENT_BUS` 替换为 `NeoForge.EVENT_BUS`

## Task 4: 迁移事件系统 (EventBus.java, ClientEventBus.java, EFTLM_Animations.java)
- [ ] 4.1: 将所有 `@Mod.EventBusSubscriber` 替换为 `@EventBusSubscriber`（从 `net.neoforged.fml.common.EventBusSubscriber` 导入），`Bus.FORGE` → `Bus.GAME`
- [ ] 4.2: 将所有 `@SubscribeEvent` 导入从 `net.minecraftforge.eventbus.api.SubscribeEvent` → `net.neoforged.bus.api.SubscribeEvent`
- [ ] 4.3: 更新事件类导入：`net.minecraftforge.event.*` → `net.neoforged.neoforge.event.*`
- [ ] 4.4: 更新 `FMLCommonSetupEvent`、`FMLClientSetupEvent` 等生命周期事件导入
- [ ] 4.5: 更新 `Dist` 和客户端相关注解导入从 `net.minecraftforge.api.distmarker.*` → `net.neoforged.api.distmarker.*`
- [ ] 4.6: 更新客户端事件导入：`net.minecraftforge.client.event.*` → `net.neoforged.neoforge.client.event.*`

## Task 5: 迁移自定义事件 API (API/Event/*.java)
- [ ] 5.1: 更新 `AbstractMaidEvent.java` — 事件基类导入从 `net.minecraftforge.eventbus.api.Event` → `net.neoforged.bus.api.Event`
- [ ] 5.2: 更新 `MaidHurtTargetEvent.java` — `@Cancelable` 注解导入从 `net.minecraftforge.eventbus.api.Cancelable` → `net.neoforged.bus.api.Cancelable`
- [ ] 5.3: 更新 `MaidSkillBuildEvent.java` — `GenericEvent`、`IModBusEvent` 等接口迁移到 NeoForge 对应类
- [ ] 5.4: 更新 `CombatBehaviorsEvent.java` — 事件基类导入更新

## Task 6: 迁移注册系统 (Register/*.java)
- [ ] 6.1: 更新 `EFTLM_Item.java` — `DeferredRegister.create(ForgeRegistries.ITEMS, modid)` → `DeferredRegister.create(BuiltInRegistries.ITEM, modid)` 或使用 `DeferredRegister.createItems(modid)`，`RegistryObject` → `DeferredHolder`（或 NeoForge 对应类型），更新导入包名
- [ ] 6.2: 更新 `EFTLM_Menu.java` — 同上，菜单类型注册适配
- [ ] 6.3: 更新 `EFTLM_Tab.java` — 创意模式标签注册适配

## Task 7: 迁移网络系统 (Network/*.java)
- [ ] 7.1: 重写 `PacketHandler.java` — 将 `SimpleChannel`/`NetworkRegistry` 替换为 NeoForge 的 payload-based 网络系统（`CustomPacketPayload`、`StreamCodec`、`PayloadRegistrar`），或如果 NeoForge 1.21.1 仍支持 SimpleChannel 则适配新包名
- [ ] 7.2: 更新 `BasePacket.java` — 适配新的网络接口
- [ ] 7.3: 更新 `OpenMaidSkillScreenPacket.java` — 适配新的网络接口，`NetworkHooks` 替换
- [ ] 7.4: 更新 `PacketSend.java` — `PacketDistributor` 导入更新

## Task 8: 迁移其他 Java 文件
- [ ] 8.1: 更新 `Capability/MaidPatch.java` — 更新所有 `net.minecraftforge.*` 导入，更新 `MinecraftForge.EVENT_BUS` → `NeoForge.EVENT_BUS`
- [ ] 8.2: 更新 `Capability/ClientMaidPatch.java` — 更新导入
- [ ] 8.3: 更新 `Compat/CompatModList.java` — `ModList` 导入从 `net.minecraftforge.fml.ModList` → `net.neoforged.fml.ModList`
- [ ] 8.4: 更新 `Compat/EFNCompat.java` — 更新导入
- [ ] 8.5: 更新 `Inventory/MaidSkillContainer.java` — `IForgeMenuType` 导入更新
- [ ] 8.6: 更新 `Item/MaidSkillBookItem.java` — `Dist`、`OnlyIn`、`DistExecutor` 导入更新
- [ ] 8.7: 更新 `Command/MaidSkillCommand.java` — `RegisterCommandsEvent` 导入更新
- [ ] 8.8: 更新 `Skill/MaidSkillManager.java` — `ModLoader` 导入更新
- [ ] 8.9: 更新 `Model/Mesh/MaidMesh.java` — `Dist`、`OnlyIn` 导入更新
- [ ] 8.10: 更新 `Render/PatchedMaidRenderer.java` — `Dist`、`OnlyIn` 导入更新
- [ ] 8.11: 更新 `Render/Gui/MaidHealthBar.java` — `Dist`、`OnlyIn` 导入更新
- [ ] 8.12: 更新 `Render/Gui/MaidSkillBookScreen.java` — `ForgeHooksClient` 导入更新
- [ ] 8.13: 更新 `TLM/EFTLM_Compat.java` — 更新导入
- [ ] 8.14: 更新 `TLM/Task/FightModeTask.java` — 更新导入
- [ ] 8.15: 更新所有 Mixin 文件 — 检查 Mixin 是否需要适配 NeoForge 的 Mixin 配置
- [ ] 8.16: 更新所有 Animation/CombatBehavior 相关文件 — 更新导入
- [ ] 8.17: 更新所有 Skill 相关文件 — 更新导入
- [ ] 8.18: 更新所有 Render/Gui 相关文件 — 更新导入
- [ ] 8.19: 更新所有 Model 相关文件 — 更新导入

## Task 9: 处理 libs/ 依赖兼容性
- [ ] 9.1: 检查 libs/ 中每个 jar 的兼容性（EpicFight-Nightfall、VIX、Fancy-Trail、Nightfall-Enhance、indestructible、ef_skin、ef_anim_phy），确认是否有 1.21.1 NeoForge 版本
- [ ] 9.2: 更新 build.gradle 中的本地依赖声明，适配 NeoForge 的依赖格式（移除 `fg.deobf()`，使用 NeoForge 的方式引用本地 jar）
- [ ] 9.3: 更新 CurseForge/Modrinth 远程依赖版本到 1.21.1 NeoForge 对应版本（epicfight、touhou_little_maid、epic_fight_avalon）

## Task 10: 构建验证
- [ ] 10.1: 执行 `./gradlew build` 验证项目能够成功编译
- [ ] 10.2: 修复编译过程中发现的所有错误
- [ ] 10.3: 确认生成的 jar 文件格式正确

# Task Dependencies
- Task 2 依赖 Task 1（构建配置先完成）
- Task 3-8 依赖 Task 1 和 Task 2（配置和资源文件先完成）
- Task 3-8 之间可以并行执行
- Task 9 依赖 Task 1（构建配置格式确定后才能更新依赖声明）
- Task 10 依赖 Task 3-9 全部完成
