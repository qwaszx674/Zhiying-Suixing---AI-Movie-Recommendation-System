@echo off
chcp 65001
setlocal enabledelayedexpansion

:: 从 93 开始编号
set num=91

:: 按【修改时间】升序（最早→最晚）只处理 .png
for /f "delims=" %%f in ('dir /a-d /b /od *.png') do (
    ren "%%f" "!num!.png"
    set /a num+=1
)

echo 已按时间顺序重命名完成！
pause