@echo off
rem Double-click to compile and run AcceptanceCheck (campus lunch reservation)
rem Steps: 1) make out folder  2) javac compile  3) run AcceptanceCheck  4) optionally run Main

cd /d "%~dp0"

where javac >nul 2>nul
if errorlevel 1 (
    echo [ERROR] javac not found. Java JDK is not installed on this computer.
    echo         Please open this folder with IntelliJ IDEA and run AcceptanceCheck instead.
    pause
    exit /b 1
)

if not exist out mkdir out

echo === Compiling ===
javac -encoding UTF-8 -d out src\*.java
if errorlevel 1 (
    echo [ERROR] Compile failed. See the messages above.
    pause
    exit /b 1
)

echo.
echo === AcceptanceCheck ===
java -cp out AcceptanceCheck

echo.
set RUNMAIN=
set /p RUNMAIN=Run Main to demo the lunch counter? (Y/N):
if /i "%RUNMAIN%"=="Y" java -cp out Main

echo.
pause
