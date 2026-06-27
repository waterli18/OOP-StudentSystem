@echo off
chcp 65001
echo ======================================
echo 正在编译Java代码...
echo ======================================
javac -encoding UTF-8 -d bin -cp "lib/*" src/dao/*.java src/entity/*.java src/util/*.java src/view/*.java
if %errorlevel% neq 0 (
    echo ❌ 编译失败！请检查代码是否有错误
    pause
    exit /b 1
)
echo ✅ 编译成功！正在打包JAR文件（包含MySQL驱动）...
echo ======================================
:: 核心修复：把lib里的所有JAR包完整打进最终的StudentManagementSystem.jar
jar cvfm StudentManagementSystem.jar manifest.txt -C bin . -C lib .
if %errorlevel% neq 0 (
    echo ❌ 打包失败！
    pause
    exit /b 1
)
echo ✅ 打包成功！StudentManagementSystem.jar已生成（包含完整驱动）
echo ======================================
pause