# Script to run cursorSeleniumTest.Test1 with correct classpath
# This includes Maven dependencies

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectRoot

# Build classpath: bin directory + all JARs from lib directory
$libJars = Get-ChildItem -Path "$projectRoot\lib" -Filter *.jar -ErrorAction SilentlyContinue | ForEach-Object { $_.FullName }
$classpath = "$projectRoot\bin"

if ($libJars) {
    $classpath += ";" + ($libJars -join ";")
}

Write-Host "Running cursorSeleniumTest.Test1..."
Write-Host "Classpath: $classpath"
Write-Host ""

java -cp $classpath cursorSeleniumTest.Test1
