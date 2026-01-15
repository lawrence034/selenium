# Fix "Could not find or load main class" Error in Eclipse

## Issue
You're getting: `Error: Could not find or load main class cursorSeleniumTest.Test1`

## Solution Steps:

### Step 1: Clean and Build the Project
1. In Eclipse, right-click on the project (`JAVE_PRACTICE`)
2. Select **Project → Clean...**
3. Select your project and click **Clean**
4. This will recompile all source files

### Step 2: Refresh Maven Project
1. Right-click on the project (`JAVE_PRACTICE`)
2. Select **Maven → Update Project...**
3. Check "Force Update of Snapshots/Releases"
4. Click **OK**
5. This ensures Maven dependencies are properly configured

### Step 3: Verify the Class File Exists
1. In Eclipse's Package Explorer, expand:
   - `bin` folder
   - `cursorSeleniumTest` package
   - You should see `Test1.class` file
2. If the class file is missing, the source file might not be compiled. Go to Step 1.

### Step 4: Try Running Again
1. Right-click on `Test1.java` (the source file, NOT the .class file)
2. Select **Run As → Java Application**

## Alternative: Run from Source File
- Always right-click on the **`.java` source file**, not the `.class` file
- Eclipse will compile and run it automatically

## If Still Not Working:

### Check Build Path
1. Right-click project → **Properties**
2. Go to **Java Build Path**
3. Check the **Source** tab - should show `src` folder
4. Check the **Libraries** tab - should show Maven Dependencies or your JAR files

### Check Package Declaration
- Make sure `Test1.java` has `package cursorSeleniumTest;` at the top
- Make sure the file is in `src/cursorSeleniumTest/Test1.java` (folder structure matches package)

### Re-import as Maven Project (Last Resort)
1. Right-click project → **Delete** (choose "Delete project contents from disk" if you want to remove it completely)
2. **File → Import → Maven → Existing Maven Projects**
3. Browse to `C:\Users\iammk\eclipse-workspace\JAVE_PRACTICE`
4. Select the project and click **Finish**
