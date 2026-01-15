@echo off
cd /d "%~dp0"
echo Running cursorSeleniumTest.Test1...
echo Current directory: %CD%
echo.
java -cp "bin;lib\*" cursorSeleniumTest.Test1
pause
