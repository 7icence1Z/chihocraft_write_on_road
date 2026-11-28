# ChihoCraft Write On Road

用于 Minecraft Forge 1.12.2 的道路文字标识 Mod。

- Mod 名称：ChihoCraft Write On Road
- Mod ID：`chihocraft_write_on_road`
- 作者：7icence1Z
- 当前版本：`1.0.1`
- 依赖：ChihoCraft Customized

## 使用

在创造模式的“道路(其他)”标签中取得“道路文字工具”，放置后右键打开编辑界面。

编辑界面支持：

- 多行文字和滚动输入框
- RGB 十六进制颜色、字号和透明度
- 左对齐、居中、右对齐
- X/Y/Z 偏移、缩放和旋转
- MC 默认字体、黑体、Alte DIN 1451、Terminus、Sarasa Gothic CL/HC/J
- 加粗

设置会保存到方块的 TileEntity/NBT，并通过网络同步到服务端。字体许可说明见 `THIRD_PARTY_NOTICES.md`。

## 构建

需要 JDK 8。PowerShell 中执行：

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.482.8-hotspot"
.\gradlew.bat clean build --no-daemon
```

构建产物：`build/libs/ChihoCraft_Write_On_Road-1.0.1.jar`

将该 JAR 放入 Forge 1.12.2 客户端的 `mods` 文件夹，并同时安装 ChihoCraft Customized。
