#!/bin/bash
# Academic Core Student Management System - Bash Launcher
# This script compiles and runs the application

cd "$(dirname "$0")"

echo ""
echo "==================================================="
echo "   ACADEMIC CORE - STUDENT MANAGEMENT SYSTEM"
echo "            Professional Edition v1.0"
echo "==================================================="
echo ""

echo "[*] Checking if bin directory exists..."
mkdir -p bin

echo "[*] Compiling source files..."
cd src/main/java

javac -encoding UTF-8 -d ../../../bin \
    com/academiccore/*.java \
    com/academiccore/model/*.java \
    com/academiccore/manager/*.java \
    com/academiccore/persistence/*.java \
    com/academiccore/ui/*.java

if [ $? -ne 0 ]; then
    echo "[ERROR] Compilation failed!"
    exit 1
fi

echo "[SUCCESS] Compilation complete!"
echo ""
echo "[*] Starting application..."
cd ../../../bin

java -cp . com.academiccore.AcademicCoreApplication
