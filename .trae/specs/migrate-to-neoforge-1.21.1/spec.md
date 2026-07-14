# NeoForge 1.21.1 迁移规格文档

## Why
当前项目基于 Forge 1.20.1，需要升级到 NeoForge 1.21.1 以支持新版本 Minecraft。Forge 和 NeoForge 的 API 存在根本性差异，需要进行包名、API 调用和配置文件的适配性修改，同时保持原有功能逻辑不变。

## What Changes
- **BREAKING**: 将构建系统从 ForgeGradle 迁移到 NeoGradle
- **BREAKING**: 将所有 Java 源文件中的 `net.minecraftforge.*` 包名替换为 `net.neoforged.*`
- **BREAKING**: 将 `mods.toml` 转换为 `neoforge.mods.toml` 格式
- **BREAKING**: 更新网络系统从 SimpleChannel 到 NeoForge 的新网络 API
- **BREAKING**: 更新 DeferredRegister、事件系统等 API 调用
- **BREAKING**: Java 版本从 17 升级到 21
- **BREAKING**: 处理 libs/ 文件夹中的依赖兼容性（EpicFight-Nightfall、VIX、Fancy-Trail 等）
- 更新 Minecraft 版本从 1.20.1 到 1.21.1
- 更新映射版本到 1.21.1 对应的 parchment

## Impact
- Affected specs: 项目构建配置、所有 Java 源代码、资源文件配置
- Affected code: 
  - build.gradle（完全重写）
  - gradle.properties（版本更新）
  - src/main/resources/META-INF/mods.toml → neoforge.mods.toml
  - 所有 Java 源文件中的包名和 API 调用
  - libs/ 文件夹中的依赖需要 1.21.1 NeoForge 版本

## ADDED Requirements
### Requirement: NeoForge 构建配置
系统 SHALL 使用 NeoGradle 插件构建项目，配置 NeoForge 1.21.1 依赖。

#### Scenario: 构建成功
- **WHEN** 执行 `./gradlew build`
- **THEN** 项目能够成功编译并生成 jar 文件

### Requirement: NeoForge 模组配置
系统 SHALL 使用 neoforge.mods.toml 格式定义模组元数据。

#### Scenario: 模组加载
- **WHEN** 在 NeoForge 1.21.1 环境中加载模组
- **THEN** 模组能够正确注册并运行

### Requirement: 网络系统迁移
系统 SHALL 使用 NeoForge 的新网络 API 替换原有的 SimpleChannel。

#### Scenario: 网络包发送和接收
- **WHEN** 客户端和服务器发送网络包
- **THEN** 网络包能够正确编解码和处理

### Requirement: 依赖兼容处理
系统 SHALL 处理 libs/ 文件夹中的依赖，确保它们与 1.21.1 NeoForge 兼容。

#### Scenario: 依赖加载
- **WHEN** 项目构建时
- **THEN** 所有依赖能够正确解析和链接

## MODIFIED Requirements
### Requirement: 包名和 API 调用
所有 Java 源文件中的 `net.minecraftforge.*` 包名 SHALL 替换为 `net.neoforged.*`，同时保持原有功能逻辑不变。

#### Scenario: 包名替换
- **WHEN** 编译 Java 源代码
- **THEN** 所有导入语句使用 NeoForge 包名，代码逻辑保持不变

### Requirement: 事件系统
系统 SHALL 使用 NeoForge 的事件系统替换原有的 Forge 事件系统。

#### Scenario: 事件注册和触发
- **WHEN** 注册和触发事件
- **THEN** 使用 NeoForge 的 @SubscribeEvent 和事件总线

### Requirement: 注册系统
系统 SHALL 使用 NeoForge 的 DeferredRegister API。

#### Scenario: 物品和方块注册
- **WHEN** 注册物品、方块、菜单等
- **THEN** 使用 NeoForge 的 DeferredRegister 和 RegistryObject

## REMOVED Requirements
### Requirement: Forge 构建系统
**Reason**: 迁移到 NeoForge，不再使用 Forge
**Migration**: 完全替换为 NeoGradle 构建系统

### Requirement: Forge 网络系统
**Reason**: NeoForge 使用新的网络 API
**Migration**: 替换为 NeoForge 的网络系统
