@echo off
chcp 65001 >nul
echo ================================================
echo 电影推荐系统 - 项目启动脚本
echo ================================================
echo.

REM 检查 Maven 是否在 PATH 中
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo [错误] 未找到 mvn 命令！
    echo 请确保 Maven 已安装并添加到系统 PATH 环境变量中
    echo.
    pause
    exit /b 1
)

REM 切换到 Movie 目录
cd /d "%~dp0Movie"

echo 当前目录: %cd%
echo.
echo 正在启动项目...
echo 访问地址: http://localhost:8081/
echo 按 Ctrl+C 停止服务器
echo.
echo ================================================
echo.

mvn tomcat7:run

pause
