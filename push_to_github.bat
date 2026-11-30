@echo off
chcp 65001 > nul
set SCRIPT_DIR=%~dp0
cd /d "%SCRIPT_DIR%"

echo ========================================================
echo   Відправка проекту на GitHub (Prokhor1337)
echo ========================================================
echo 1. Відкрийте браузер і створіть новий порожній репозиторій:
echo    https://github.com/new
echo    Назва репозиторію: Lab3_RepairWorkshop
echo.
echo 2. Після створення натисніть будь-яку клавішу для пушу...
pause

git push -u origin main
echo.
pause
