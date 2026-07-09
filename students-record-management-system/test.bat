@echo off
setlocal
cd /d "%~dp0"
set "OUT_DIR=%TEMP%\students-record-management-system-out"
if exist "%OUT_DIR%" rmdir /s /q "%OUT_DIR%"
mkdir "%OUT_DIR%"
javac -d "%OUT_DIR%" src\com\oamoah\students\*.java src\com\oamoah\students\exception\*.java src\com\oamoah\students\formatter\*.java src\com\oamoah\students\gui\*.java src\com\oamoah\students\model\*.java src\com\oamoah\students\service\*.java
if errorlevel 1 (
  echo Build failed.
  pause
  exit /b 1
)
java -cp "%OUT_DIR%" com.oamoah.students.TestHarness
pause
