# ChihoCraft Write On Road

作者为 7icence1Z 的 Minecraft Forge 1.12.2 mod，用于在道路表面放置可编辑的文字标识。

## 功能

- 道路创造标签中的“文本道路标识笔”方块。
- 右键打开编辑界面，保存文本、颜色、字号、XYZ 偏移和 XYZ 缩放。
- 支持 `\\n` 换行。
- 文字数据通过 TileEntity/NBT 保存，并通过网络包同步到服务端。
- 默认根据放置时玩家朝向确定文字朝向。

## 构建

需要 JDK 8：

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.482.8-hotspot"
.\gradlew.bat build --no-daemon
```

成品位于 `build/libs/ChihoCraft_Write_On_Road-1.0.0.jar`。

## 使用

将 JAR 放入 Forge 1.12.2 的 `mods` 文件夹，在创造模式的道路文本标签中取出方块，放置后右键编辑。



