@echo off
title AI电影推荐服务
color 0A
echo ==========================================
echo   正在启动 AI 电影推荐服务...
echo   端口: 8000
echo ==========================================
echo.

:: 切换到脚本所在目录
cd /d "%~dp0"

:: 启动 Python 服务
python ai_recommend_service.py

echo.
echo 服务已结束
pause
