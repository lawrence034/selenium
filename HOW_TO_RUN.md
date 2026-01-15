# How to Run cursorSeleniumTest.Test1

## Method 1: Using Batch File (Easiest)
Double-click `run-test1-verified.bat` or run:
```cmd
run-test1-verified.bat
```

## Method 2: Using Command Line
1. Open Command Prompt or PowerShell
2. Navigate to the project directory:
   ```cmd
   cd C:\Users\iammk\eclipse-workspace\JAVE_PRACTICE
   ```
3. Run the class:
   ```cmd
   java -cp "bin;lib\*" cursorSeleniumTest.Test1
   ```

## Important Notes:
- **Must run from the project root directory** (`JAVE_PRACTICE`)
- Use quotes around the classpath: `"bin;lib\*"`
- Use semicolon (`;`) on Windows, not colon (`:`)
- The `lib\*` includes all Maven dependencies

## If you get "Could not find or load main class" error:
1. Make sure you're in the project root directory
2. Check that `bin\cursorSeleniumTest\Test1.class` exists
3. Make sure `lib` folder exists with JAR files
4. Use the exact command: `java -cp "bin;lib\*" cursorSeleniumTest.Test1`

## If dependencies are missing:
Run this to copy Maven dependencies:
```cmd
mvn dependency:copy-dependencies -DoutputDirectory=lib
```
