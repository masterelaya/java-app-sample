@echo off
echo Compiling Healthcare Provider Member Claims System...
echo.

REM Create output directory
if not exist "target\classes" mkdir "target\classes"

REM Compile all Java files
javac -d target\classes -sourcepath src\main\java src\main\java\com\healthcare\*.java src\main\java\com\healthcare\model\*.java src\main\java\com\healthcare\repository\*.java src\main\java\com\healthcare\repository\impl\*.java src\main\java\com\healthcare\service\*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Running the application...
    echo.
    echo ========================================
    java -cp "target\classes" com.healthcare.HealthcareApplication
    echo ========================================
    echo.
    echo Application completed!
) else (
    echo Compilation failed!
    exit /b 1
)

pause
