@echo off
echo ========================================
echo Spring Boot MySQL & Redis Demo
echo ========================================
echo.

echo 1. 检查环境...
where java >nul 2>nul
if %errorlevel% neq 0 (
    echo 错误: 未找到Java，请安装Java 8+
    pause
    exit /b 1
)

where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo 警告: 未找到Maven，将尝试直接运行jar文件
    goto check_jar
)

echo Java和Maven环境检查通过
echo.

:check_jar
if exist "..\target\demo-1.0.0.jar" (
    echo 发现已编译的jar文件
    goto run_jar
)

echo 2. 编译项目...
cd ..
call mvn clean package -DskipTests
if %errorlevel% neq 0 (
    echo 错误: 编译失败
    pause
    exit /b 1
)

:run_jar
echo.
echo 3. 启动应用...
echo 请确保:
echo   - MySQL服务已启动 (端口: 3306)
echo   - Redis服务已启动 (端口: 6379)
echo   - 数据库'demo_db'已创建
echo.
echo 应用将在 http://localhost:8082 启动
echo 按Ctrl+C停止应用
echo.

if exist "..\target\demo-1.0.0.jar" (
    java -jar ..\target\demo-1.0.0.jar
) else (
    echo 错误: 未找到可执行的jar文件
    pause
    exit /b 1
)