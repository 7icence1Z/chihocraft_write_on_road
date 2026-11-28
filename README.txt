ChihoCraft Write On Road 1.0.1
================================

这是一个 Minecraft Forge 1.12.2 道路文字标识 Mod。

项目标识
--------
Mod 名称：ChihoCraft Write On Road
Mod ID：chihocraft_write_on_road
Minecraft：1.12.2
Forge：14.23.5.2768
作者：7icence1Z
依赖：ChihoCraft Customized

快速使用
--------
在 ChihoCraft Customized 的“道路(其他)”创造标签中取得“道路文字工具”，放置后右键编辑。

编辑界面支持多行文字、RGB 颜色、字号、透明度、三种对齐方式、XYZ 偏移、XYZ 缩放、平面旋转（度）、MC 默认字体、黑体、Alte DIN 1451、Terminus、Sarasa Gothic CL/HC/J 和加粗。
设置保存到方块 NBT，并通过网络同步。文字按方块上方世界光照渲染，不使用强制全亮度或发光效果。

构建
----
需要 JDK 8：

$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.482.8-hotspot"
.\gradlew.bat clean build --no-daemon

产物：build/libs/ChihoCraft_Write_On_Road-1.0.1.jar
部署位置：D:\Minecraft\chiho\chihocraft client 502\.minecraft\mods

限制
----
文字最多 256 个字符；字号范围为 0.5–15；透明度范围为 0%–100%；旋转范围为 -360–360 度。字体许可说明见 THIRD_PARTY_NOTICES.md。

