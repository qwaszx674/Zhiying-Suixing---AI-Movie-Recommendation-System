@echo off
chcp 65001 >nul
echo ================================================
echo 电影推荐系统 - 数据库初始化脚本
echo ================================================
echo.

REM 检查 MySQL 是否在 PATH 中
where mysql >nul 2>nul
if %errorlevel% neq 0 (
    echo [错误] 未找到 mysql 命令！
    echo 请确保 MySQL 已安装并添加到系统 PATH 环境变量中
    echo.
    pause
    exit /b 1
)

echo 请输入 MySQL 用户名（默认: root）:
set /p MYSQL_USER=
if "%MYSQL_USER%"=="" set MYSQL_USER=root

echo 请输入 MySQL 密码:
set /p MYSQL_PASSWORD=

echo.
echo 正在初始化数据库...
echo 脚本: 完整数据库初始化.sql
echo.

mysql -u %MYSQL_USER% -p%MYSQL_PASSWORD% < "完整数据库初始化.sql"

if %errorlevel% equ 0 (
    echo.
    echo ================================================
    echo 数据库初始化成功！
    echo ================================================
    echo.
    echo 测试账号:
    echo   管理员: admin / admin123
    echo   用户1:  testuser1 / 123456
    echo   用户2:  testuser2 / 123456
    echo.
) else (
    echo.
    echo [错误] 数据库初始化失败！
    echo 请检查用户名和密码是否正确。
    echo.
)

pause
