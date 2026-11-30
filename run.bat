@echo off
chcp 65001 > nul
set SCRIPT_DIR=%~dp0
cd /d "%SCRIPT_DIR%"

if not exist "target\classes\ua\duikt\workshop\Main.class" (
    echo [УВАГА] Класи не знайдено. Спочатку компілюємо проект...
    call build.bat
)

echo ========================================================
echo   Запуск додатку: Repair Workshop (Lab 3.1)
echo ========================================================
java -Dfile.encoding=UTF-8 -cp "lib\postgresql-42.7.4.jar;target\classes" ua.duikt.workshop.Main
pause
