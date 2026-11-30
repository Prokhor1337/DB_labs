@echo off
chcp 65001 > nul
set SCRIPT_DIR=%~dp0
cd /d "%SCRIPT_DIR%"

if not exist "target\classes\ua\duikt\workshop\Main.class" (
    call build.bat
)

java -Dfile.encoding=UTF-8 -cp "target/classes;lib/*" ua.duikt.workshop.Main
pause
