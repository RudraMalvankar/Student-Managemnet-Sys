@echo off
REM Automated Git Setup Script for Student Management System
REM This script initializes git, commits, and pushes to GitHub

echo.
echo ===============================================
echo Git Setup & Push to GitHub
echo ===============================================
echo.

REM Get current directory
cd /d "%~dp0"

REM Check if git is installed
where git >nul 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] Git is not installed or not in PATH
    echo Please install Git from https://git-scm.com/
    pause
    exit /b 1
)

echo [*] Git found. Proceeding...
echo.

REM Initialize repository
echo [1/7] Initializing Git repository...
git init
if %errorlevel% neq 0 (
    echo [ERROR] Failed to initialize repository
    pause
    exit /b 1
)
echo [SUCCESS] Repository initialized
echo.

REM Add all files
echo [2/7] Adding all files to git...
git add .
if %errorlevel% neq 0 (
    echo [ERROR] Failed to add files
    pause
    exit /b 1
)
echo [SUCCESS] Files added
echo.

REM Create first commit
echo [3/7] Creating first commit...
git commit -m "Initial commit: Add Academic Core Student Management System"
if %errorlevel% neq 0 (
    echo [ERROR] Failed to create commit
    echo Note: If repository already exists, this is normal
    echo.
)
echo [SUCCESS] Commit created
echo.

REM Set main branch
echo [4/7] Setting main branch...
git branch -M main
if %errorlevel% neq 0 (
    echo [WARNING] Could not set main branch (may already be set)
)
echo.

REM Add remote
echo [5/7] Adding remote repository...
git remote remove origin 2>nul
git remote add origin https://github.com/RudraMalvankar/Student-Managemnet-Sys.git
if %errorlevel% neq 0 (
    echo [ERROR] Failed to add remote
    pause
    exit /b 1
)
echo [SUCCESS] Remote repository added
echo.

REM Check git configuration
echo [6/7] Checking Git configuration...
git config user.name >nul 2>nul
if %errorlevel% neq 0 (
    echo [WARNING] Git user not configured
    echo Please run:
    echo   git config --global user.name "Your Name"
    echo   git config --global user.email "your.email@example.com"
    echo.
    set /p username="Enter your name: "
    set /p email="Enter your email: "
    git config --global user.name "%username%"
    git config --global user.email "%email%"
)
echo [SUCCESS] Git configuration verified
echo.

REM Display push instructions
echo [7/7] Ready to push to GitHub
echo.
echo ===============================================
echo Next Steps:
echo ===============================================
echo.
echo To authenticate with GitHub, you have two options:
echo.
echo Option 1: Use Personal Access Token
echo   1. Go to: https://github.com/settings/tokens
echo   2. Create a token with 'repo' scope
echo   3. When prompted for password, paste the token
echo.
echo Option 2: Use GitHub CLI
echo   1. Install GitHub CLI: https://cli.github.com/
echo   2. Run: gh auth login
echo.
echo Run this command to push:
echo   git push -u origin main
echo.
echo ===============================================
echo.

REM Ask if user wants to push now
set /p pushnow="Do you want to push now? (y/n): "
if /i "%pushnow%"=="y" (
    echo.
    echo [*] Pushing to GitHub...
    echo Note: You will be prompted for GitHub authentication
    echo.
    git push -u origin main
    if %errorlevel% neq 0 (
        echo.
        echo [ERROR] Push failed. Check your authentication.
        echo Try using a Personal Access Token instead of password.
        pause
        exit /b 1
    )
    echo.
    echo [SUCCESS] Code pushed to GitHub!
    echo Repository: https://github.com/RudraMalvankar/Student-Managemnet-Sys
    echo.
) else (
    echo.
    echo [INFO] Push cancelled. You can push later with:
    echo   git push -u origin main
    echo.
)

pause
