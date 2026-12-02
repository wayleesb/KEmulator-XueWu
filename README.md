# KEmulator Lite 0.9.8 源码工程

以指定的 `KEmulator.Lite.v0.9.8.Portable` 为基准恢复 Java 核心、SWT 界面、Win32 启动器和 `emulator.dll`。界面文字、资源、配置、Java API 与 JNI 名称沿用原版。

复刻版权信息：© 雪舞复刻，联系邮箱 `784055837@qq.com`，显示于版本信息与“关于”窗口。关于窗口中的原作者信息继续保留。

## 构建与运行

当前构建环境：Windows、Python 3.9 以上、JDK 11、Visual Studio 2026 的 MSVC Win32 工具和 Windows SDK。应用运行时使用随包固定的 32 位 JRE 1.4.2_17。

在工程目录运行：

```powershell
.\build.ps1
```

也可以从任意目录执行：

```powershell
python H:\KEmulator\tools\build.py
```

便携版输出到 `dist\KEmulator.Lite.v0.9.8.Portable`。在该目录双击 `KEmulator.exe`；命令行启动游戏时，保持工作目录为便携版目录，与原启动器的规则一致：

```powershell
Set-Location H:\KEmulator\dist\KEmulator.Lite.v0.9.8.Portable
.\KEmulator.exe 'C:\Users\Administrator\Desktop\PhantomSpider-128.jar'
```

`property.txt`、RMS、截图等运行数据写入便携目录。重新构建保留已有 `property.txt` 和运行数据。
更新已有便携版前，先退出该目录中正在运行的程序。

## 界面语言设置

打开 **View → Options... → System → Interface language**（中文界面为 **视图 → 选项 → 系统 → 界面语言**），选择简体中文、English 或 Русский，点击确定，退出并重新启动模拟器后生效。点击取消不会保存语言选择。

“默认语言包”沿用 `language/default.txt`，兼容手动维护的翻译。选择结果保存在 `property.txt` 的 `InterfaceLanguage` 属性中，重建保留已有设置。此选项只影响模拟器界面；游戏的 `microedition.locale` 不受影响。

## PhantomSpider-160.jar 启动配置

此版本游戏的清单限定 `Nokia-Platform: Nokia*`，初始化时检查 `microedition.platform`。使用索爱机型时，游戏会主动执行 `System.exit(0)`，原版模拟器也会立即退出。

当前 `dist` 便携版已设置为 `Nokia 6101`、128×160，可直接加载该游戏。后续切换机型后，可在设置中重新选择此机型，或从便携版目录运行：

```powershell
.\KEmulator.exe 'C:\Users\Administrator\Desktop\PhantomSpider-160.jar' -device 'Nokia 6101'
```

选择机型后同时核对屏幕宽高为 128、160。`resources/property.txt` 保留原包默认配置；首次构建全新便携目录时仍需按游戏选择机型。此次处理只调整发行目录的设备配置，核心程序与游戏 JAR 均未修改。实测记录见 [160 版启动检查](docs/PHANTOM160.md)。

## 工程内容

| 目录 | 内容 |
| --- | --- |
| `src/java` | 457 个核心类的可编译 Java 源码，包含模拟器、界面及 J2ME/厂商 API 实现 |
| `src/native` | C++ 启动器、JNI、原始图标和清单；矩阵例程保留 IDA 核对过的 x86 汇编指令顺序 |
| `resources` | 原版图片、设备定义、语言及默认配置；核心 ABI 清单 |
| `vendor` | 固定的第三方类库、DLL、JRE 和构建工具 |
| `tools` | 构建、符号恢复和结构验证工具 |
| `tests` | 原版与重建版共用的 MIDlet 差分测试、原生接口测试 |
| `docs/analysis` | IDA 伪代码、汇编证据、源码与原名称之间的映射 |
| `docs/validation` | 实际构建、差分结果和界面对照记录 |
| `reference` | 原包分析样本和基线哈希；不参与正常构建及便携版运行 |

原包 1,644 个 Java 类中，457 个核心类由本工程源码编译。另 1,187 个第三方类及外部库按已确认的范围保留原版二进制。正常构建不联网，也不读取原版核心 JAR。

## 修改源码

原版混淆名称包含 Windows 文件名大小写冲突、重复字段及仅返回类型不同的方法。Java 源码使用 `Recovered_…`、`__f_…`、`__m_…` 等唯一名称；最终打包时按 `docs/analysis/symbols.tsv` 恢复原有二进制名称和描述符。

原始 JVM 类 `emulator.ui.swt.bj` 没有构造器，Java 编译器会额外生成默认构造器，恢复阶段移除这一编译器产物。其余核心类的字段、方法和访问属性由 ABI 检查约束。
修改现有方法后可直接重建；扩展接口时，需要同步维护符号映射和扩展清单。`resources/abi-core.json` 保留原版 ABI；`resources/extensions.json` 单独列出本次语言设置新增的两个私有字段，验证器仍检查全部原版成员和未声明的额外成员。

编译失败会直接终止构建。构建过程不会用原版核心类补齐缺失实现。

## 验证命令

```powershell
python tools\verify_artifacts.py
python tests\run_native.py
python tests\run_launcher.py
python tests\run_differential.py
python tests\clean_build.py
python tests\final_audit.py
```

差分测试需要指定的原版便携包及 `PhantomSpider-128.jar` 作为比较基准，运行在 `build` 下的隔离目录。HTTP 测试只访问本机临时服务器；注册表测试将测试进程的 HKCR 重定向到临时 HKCU 测试键。测试不会改写原版程序目录及用户的真实 JAR 文件关联。

验证结果和未覆盖范围见 [验收记录](docs/VALIDATION.md)。源码还原与关键修正依据见 [还原说明](docs/RECOVERY.md)。
