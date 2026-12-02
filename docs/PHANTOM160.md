# Phantom Spider 160 版启动退出检查

## 原因

样本：`C:\Users\Administrator\Desktop\PhantomSpider-160.jar`，版本 1.2，SHA-256：`5cd9f209696a3e18180c28b0dcd48d9dc573589c2257ecb5df7902b9cb658be8`。

游戏清单包含 `Nokia-Platform: Nokia*`。反编译确认，`com.nokia.mid.appl.spider.a` 的静态初始化器调用私有 `a()`，读取清单并将其平台模式与 `System.getProperty("microedition.platform")` 匹配；不匹配时调用 `System.exit(0)`。

当前发行目录之前配置为 `SonyEricssonW900i`、240×320。原版与重建版在隔离副本中加载同一样本，均在读取该清单后退出，退出码均为 0。此现象来自游戏的平台条件，没有出现 JVM 原生崩溃证据。

## 处理与实测

发行目录 `dist/KEmulator.Lite.v0.9.8.Portable/property.txt` 仅修改以下三个属性：

```properties
Device=Nokia 6101
SCREEN_WIDTH=128
SCREEN_HEIGHT=160
```

修改前配置备份在 `build/phantom160-ymrcaueo/release-property-before.txt`。其余配置保留。原包、游戏 JAR、Java 核心及原生程序未改动；`resources/property.txt` 继续保留原包默认值。

以 Nokia 配置运行时，原版和重建版均持续运行并显示游戏主菜单。重建版通过两次 F2 进入新游戏、开始任务，已显示实际蜘蛛、飞船及游戏 HUD。测试未发送短信，未验证全部关卡或联机功能。

隔离副本及控制台、运行日志位于 `build/phantom160-ymrcaueo/{original,rebuilt}`。机器可读记录见 `validation/phantom160.json`。
