@echo off
chcp 65001 > nul
set SCRIPT_DIR=%~dp0
cd /d "%SCRIPT_DIR%"

echo [1/2] Створення директорії target/classes...
if not exist "target\classes" mkdir "target\classes"

echo [2/2] Компіляція Java класів проекту...
javac -encoding UTF-8 -cp "lib/*" -d target/classes src/main/java/ua/duikt/workshop/model/*.java src/main/java/ua/duikt/workshop/util/*.java src/main/java/ua/duikt/workshop/repository/*.java src/main/java/ua/duikt/workshop/Main.java

if %ERRORLEVEL% equ 0 (
    echo Проект успішно скомпільовано!
) else (
    echo Помилка компіляції!
)
