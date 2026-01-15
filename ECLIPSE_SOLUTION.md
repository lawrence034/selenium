# Solution for Eclipse "Could not find or load main class" Error

## IMPORTANT: Run from the SOURCE file, not the .class file!

**Never right-click on `.class` files in Eclipse!**

### Correct Method (Step-by-Step):

1. **In Package Explorer, navigate to:**
   - `src` folder
   - `cursorSeleniumTest` package
   - `Test1.java` (the SOURCE file with green circle icon)

2. **Right-click on `Test1.java`** (NOT Test1.class)

3. **Select: Run As → Java Application**

4. If this doesn't work, continue to the steps below.

---

## If Still Getting Error:

### Method 1: Create Run Configuration Manually

1. **Right-click on `Test1.java`** (source file)
2. Select **Run As → Run Configurations...**
3. In the left panel, click **Java Application** to expand it
4. If you see "Test1" configuration, **right-click and Delete it**
5. Click **New launch configuration** (the new icon at the top)
6. Set the following:
   - **Name:** Test1 (or any name)
   - **Project:** JAVE_PRACTICE
   - **Main class:** cursorSeleniumTest.Test1
     - Click **Search...** button and select it if needed
7. Click **Apply** then **Run**

### Method 2: Delete and Recreate Run Configuration

1. **Run → Run Configurations...**
2. Expand **Java Application** in left panel
3. Find any configuration for Test1
4. **Right-click → Delete**
5. Close the dialog
6. Right-click on `Test1.java` (source file) again
7. **Run As → Java Application**

### Method 3: Check Project Build Path

1. **Right-click project → Properties**
2. **Java Build Path → Source** tab
3. Make sure `src` folder is listed as source folder
4. **Java Build Path → Libraries** tab
5. Should show "JRE System Library [JavaSE-17]" and your JAR files
6. Click **OK**

### Method 4: Clean and Rebuild

1. **Project → Clean...**
2. Select **JAVE_PRACTICE**
3. Click **Clean**
4. Wait for build to complete
5. Try running again from `Test1.java` (source file)

---

## Common Mistakes:

❌ **WRONG:** Right-clicking on `bin/cursorSeleniumTest/Test1.class`
✅ **CORRECT:** Right-clicking on `src/cursorSeleniumTest/Test1.java`

❌ **WRONG:** Running from Navigator view (shows .class files)
✅ **CORRECT:** Running from Package Explorer view (shows .java files)

---

## Verify Your Setup:

1. Make sure you can see `src/cursorSeleniumTest/Test1.java` in Package Explorer
2. The file should have a green circle icon (Java source file)
3. Open the file and verify it has `package cursorSeleniumTest;` at the top
4. Verify it has `public static void main(String[] args)` method

---

## If Nothing Works:

Try running from command line (this works as we tested):
```cmd
cd C:\Users\iammk\eclipse-workspace\JAVE_PRACTICE
java -cp "bin;lib\*" cursorSeleniumTest.Test1
```

Or double-click `run-test1-verified.bat` in the project folder.
