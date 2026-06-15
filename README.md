# claude_demo1

Java 数据结构和经典小游戏的练手项目合集。

## 📁 项目结构

```
claude_demo1/
├── BubbleSort.java   # 冒泡排序实现（基础版 + 优化版）
├── snake.html        # 贪吃蛇游戏（纯 HTML/CSS/JS 单文件）
├── plan.md           # 贪吃蛇游戏需求与设计方案
└── .gitignore        # Git 忽略配置
```

## 🧮 BubbleSort

冒泡排序的 Java 实现，包含两个版本：

- **基础版** — 经典双重循环，每轮将最大元素冒泡到末尾
- **优化版** — 增加 `swapped` 标记，无交换时提前退出，减少无效遍历

**环境要求：** JDK 8 或更高版本

**运行方式：**

```bash
# 编译并运行主程序
javac BubbleSort.java && java BubbleSort

# 运行单元测试（JUnit 5）
./run_tests.sh
```

测试覆盖了边界情况（空数组、单元素、已排序、逆序、重复元素）、随机大数据验证、以及基础版与优化版的一致性测试。

**时间复杂度：** O(n²) | **空间复杂度：** O(1) | **稳定性：** 稳定

---

## 🐍 Snake Game

基于纯 HTML/CSS/JS 单文件实现的经典贪吃蛇游戏，无需构建工具或第三方依赖，浏览器打开即玩。

### 功能特性

- ⌨️ **键盘控制** — 方向键 / WASD 控制蛇的移动方向
- 📱 **移动端适配** — 支持触摸滑动操作
- ⏸️ **暂停/继续** — 空格键切换暂停状态
- 📊 **实时计分** — 吃到食物 +10 分，实时显示
- 🚫 **反向保护** — 禁止蛇直接掉头
- 🎮 **游戏状态机** — 待开始 → 进行中 → 暂停/结束，完整状态流转

**运行方式：**

```bash
open snake.html   # macOS
# 或直接用浏览器打开 snake.html
```

---

## 🚀 快速开始

```bash
# 克隆项目
git clone https://github.com/wzl3519/claude_demo1.git
cd claude_demo1

# 运行冒泡排序
javac BubbleSort.java && java BubbleSort

# 打开贪吃蛇
open snake.html
```
