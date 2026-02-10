#!/bin/bash

echo "========================================"
echo "Spring Boot MySQL & Redis Demo"
echo "========================================"
echo ""

echo "1. 检查环境..."
if ! command -v java &> /dev/null; then
    echo "错误: 未找到Java，请安装Java 8+"
    exit 1
fi

if ! command -v mvn &> /dev/null; then
    echo "警告: 未找到Maven，将尝试直接运行jar文件"
fi

echo "Java环境检查通过"
echo ""

if [ -f "../target/demo-1.0.0.jar" ]; then
    echo "发现已编译的jar文件"
else
    echo "2. 编译项目..."
    cd ..
    mvn clean package -DskipTests
    if [ $? -ne 0 ]; then
        echo "错误: 编译失败"
        exit 1
    fi
fi

echo ""
echo "3. 启动应用..."
echo "请确保:"
echo "  - MySQL服务已启动 (端口: 3306)"
echo "  - Redis服务已启动 (端口: 6379)"
echo "  - 数据库'demo_db'已创建"
echo ""
echo "应用将在 http://localhost:8082 启动"
echo "按Ctrl+C停止应用"
echo ""

if [ -f "../target/demo-1.0.0.jar" ]; then
    java -jar ../target/demo-1.0.0.jar
else
    echo "错误: 未找到可执行的jar文件"
    exit 1
fi