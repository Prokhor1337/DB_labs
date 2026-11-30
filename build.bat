@echo off
chcp 65001 > nul
echo ========================================================
echo   Компіляція проекту: Repair Workshop (Lab 3.1)
echo ========================================================

set SCRIPT_DIR=%~dp0
cd /d "%SCRIPT_DIR%"

if not exist "target\classes" mkdir target\classes

echo Компіляція Java класів...
javac -encoding UTF-8 -cp "lib\postgresql-42.7.4.jar" -d target\classes src\main\java\ua\duikt\workshop\model\*.java src\main\java\ua\duikt\workshop\util\*.java src\main\java\ua\duikt\workshop\dao\*.java src\main\java\ua\duikt\workshop\Main.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ПОМИЛКА] Компіляція завершилася з помилкою!
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo [УСПІШНО] Проект скомпільовано в target\classes!
pause
