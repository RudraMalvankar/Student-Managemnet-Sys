@echo off
REM Academic Core Student Management System - Batch Launcher
REM This script compiles and runs the application

cd /d "%~dp0"

echo.
echo ===================================================
echo   ACADEMIC CORE - STUDENT MANAGEMENT SYSTEM
echo            Professional Edition v1.0
echo ===================================================
echo.

echo [*] Checking if bin directory exists...
if not exist "bin" mkdir bin

echo [*] Compiling source files...
cd src\main\java

javac -encoding UTF-8 -d ..\..\..\bin ^
    com\academiccore\*.java ^
    com\academiccore\model\*.java ^
    com\academiccore\manager\*.java ^
    com\academiccore\persistence\*.java ^
    com\academiccore\ui\*.java

if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo [SUCCESS] Compilation complete!
echo.
echo [*] Starting application...
cd ..\..\..\bin

java -cp . com.academiccore.AcademicCoreApplication

pause
