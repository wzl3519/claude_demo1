#!/bin/bash
# ============================================================
#  运行 BubbleSort 的 JUnit 5 测试
# ============================================================
#  用法:
#    ./run_tests.sh          # 下载依赖并运行测试
#    ./run_tests.sh --clean  # 清理下载的依赖
# ============================================================

set -e

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
JUNIT_VERSION="1.10.3"
JUNIT_JAR="junit-platform-console-standalone-${JUNIT_VERSION}.jar"
JUNIT_URL="https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/${JUNIT_VERSION}/${JUNIT_JAR}"

cd "$SCRIPT_DIR"

# --- 清理模式 ---
if [ "$1" = "--clean" ]; then
    echo "清理 JUnit jar..."
    rm -f "$JUNIT_JAR"
    rm -rf out/
    echo "完成。"
    exit 0
fi

# --- 下载 JUnit ---
if [ ! -f "$JUNIT_JAR" ]; then
    echo "下载 JUnit Platform ${JUNIT_VERSION} ..."
    if command -v curl &> /dev/null; then
        curl -sSL -o "$JUNIT_JAR" "$JUNIT_URL"
    elif command -v wget &> /dev/null; then
        wget -q -O "$JUNIT_JAR" "$JUNIT_URL"
    else
        echo "错误: 需要 curl 或 wget 来下载 JUnit。" >&2
        exit 1
    fi
    echo "JUnit 下载完成: $JUNIT_JAR"
fi

# --- 编译 ---
echo "编译源文件和测试..."
mkdir -p out
javac -cp "$JUNIT_JAR" -d out BubbleSort.java BubbleSortTest.java

# --- 运行测试 ---
echo ""
echo "========== 运行 JUnit 5 测试 =========="
java -jar "$JUNIT_JAR" execute \
    --class-path out \
    --select-class BubbleSortTest \
    --details tree

echo ""
echo "========== 测试完成 =========="
