# 浮生社区 Android 项目

这是根据 Stitch 已完成设计实现的 Android 原生项目。项目只做工程实现和界面还原，不重新设计 UI。

## 技术栈

- Kotlin
- Jetpack Compose
- Material 3
- 本地假数据 + Repository 接口预留

## 打开方式

1. 使用 Android Studio 打开当前目录：`C:\Users\19626\Desktop\Code\TFKFM`
2. 等待 Gradle Sync。
3. 如 Android Studio 提示缺少 Android SDK / Build Tools，请按提示安装。
4. 运行 `app` Debug 配置。

当前机器已检测到 JDK 17，但没有检测到 Android SDK、Gradle 或 adb，因此项目验收以 Android Studio 同步和运行方式为准。

## 已实现范围

- 访客入口、登录注册、新手引导三步
- 首页、社区、攻略、浮生助手、我的
- 帖子详情、发布帖子、举报与内容审核、社区等级成长
- 攻略详情、攻略分享长图、角色图鉴、角色详情、角色对比
- 全域招募、组合模拟、邀请码管理、图片管理、审核状态
- 消息中心、收藏与浏览历史、设置与隐私
- 组件规范、状态与异常、页面结构说明、最终交付索引

## 后端接入

UI 依赖 Repository 接口：

- `CommunityRepository`
- `GuideRepository`
- `AssistantRepository`
- `UserRepository`

第一版使用 `Fake*Repository`。后续接真实后端时替换 Repository 实现即可。
