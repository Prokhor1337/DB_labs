@echo off
chcp 65001 > nul
set SCRIPT_DIR=%~dp0
cd /d "%SCRIPT_DIR%"
call mvn -q compile exec:java -Dexec.mainClass="ua.duikt.northwind.Main"
pause
