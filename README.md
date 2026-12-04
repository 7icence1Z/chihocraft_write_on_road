# ChihoCraft Write On Road

用于 Minecraft Forge 1.12.2 的道路文字标识 Mod。放置道路文字工具后，可编辑文字并以贴图形式显示在道路上。

- 版本：`1.0.2`
- Mod ID：`chihocraft_write_on_road`
- 作者：7icence1Z
- 依赖：ChihoCraft Customized

## 使用

在“道路(其他)”创造标签中取得“道路文字工具”，放置后右键编辑，点击“应用并关闭”保存。

- 多行文字，最多 256 个字符，支持回车换行和滚动查看
- RGB 十六进制颜色、字号、透明度、加粗
- 左对齐、居中、右对齐
- XYZ 偏移、缩放及平面旋转
- MC字体、黑体、Alte DIN 1451、Terminus、Sarasa Gothic CL/HC/J

文字以缓存贴图和方块模型绘制，随环境光照变化，无自发光。所在区块加载时保持渲染，越过方块中心不会消失；设置随世界存档保存。

## 安装

客户端和服务端安装相同版本的本 Mod 及 ChihoCraft Customized。退出游戏或停服后，用 `ChihoCraft_Write_On_Road-1.0.2.jar` 替换 `mods` 中的旧版文件。

## 构建

使用 JDK 8，构建环境为 Forge `14.23.5.2768`。本地依赖文件：

```text
../chihocraft_customized_mods/workspace/mod_edit/mod/chihocraftcustomized-11.0.jar
```

在项目目录中执行：

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.482.8-hotspot"
.\gradlew.bat build --no-daemon
```

产物：`build/libs/ChihoCraft_Write_On_Road-1.0.2.jar`。

## 文档

版本记录见 `CHANGELOG.md`，项目致谢见 `CREDITS.txt`，字体与第三方许可说明见 `THIRD_PARTY_NOTICES.md`。
