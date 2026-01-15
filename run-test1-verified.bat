@echo off
REM Script to run cursorSeleniumTest.Test1 with proper classpath
cd /d "%~dp0"

echo ========================================
echo Running cursorSeleniumTest.Test1
echo ========================================
echo.

REM Check if class file exists
if not exist "bin\cursorSeleniumTest\Test1.class" (
    echo ERROR: Class file not found at bin\cursorSeleniumTest\Test1.class
    echo Please compile the Java source file first.
    pause
    exit /b 1
)

REM Check if lib folder exists
if not exist "lib" (
    echo ERROR: lib folder not found.
    echo Please run: mvn dependency:copy-dependencies -DoutputDirectory=lib
    pause
    exit /b 1
)

echo Class file found.
echo Dependencies folder found.
echo.
echo Running...
echo.

REM Run with proper classpath
java -cp "bin;lib\*" cursorSeleniumTest.Test1

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ========================================
    echo ERROR occurred (exit code: %ERRORLEVEL%)
    echo ========================================
    pause
) else (
    echo.
    echo ========================================
    echo Program completed successfully
    echo ========================================
)
