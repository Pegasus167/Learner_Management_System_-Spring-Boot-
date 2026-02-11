@echo off
setlocal

echo Compiling MediTrack...

:: Create output directory
if not exist "out" mkdir "out"

:: Compile all Java files
javac -cp "src" src/com/airtribe/meditrack/api/TestRunner.java -d out

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    exit /b 1
)

echo Compilation successful!

:: Run the application
java -cp "out" com.airtribe.meditrack.api.TestRunner

endlocal
