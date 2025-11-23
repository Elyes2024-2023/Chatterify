@echo off
echo ========================================
echo Chatterify - Simple Run (No Maven)
echo ========================================
echo.

REM Check if Java is installed
where java >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo Java is not installed or not in PATH.
    pause
    exit /b 1
)

echo Java version:
java -version
echo.

echo NOTE: This project requires JavaFX to run.
echo If you get module errors, you need to either:
echo   1. Use a JDK with JavaFX included (like Azul Zulu FX)
echo   2. Download JavaFX SDK and use compile_and_run.bat
echo.

REM Create output directory
if not exist "out" mkdir out

echo Compiling Java files...
javac -encoding UTF-8 -d out -sourcepath src src\chatterify\*.java src\chatterify\data\*.java src\chatterify\network\*.java src\chatterify\games\*.java 2>compile_errors.txt

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation failed! Check compile_errors.txt for details.
    type compile_errors.txt
    echo.
    echo This is likely because JavaFX is not included in your JDK.
    echo.
    echo SOLUTION:
    echo 1. Download JavaFX SDK from: https://gluonhq.com/products/javafx/
    echo 2. Extract it to a folder (e.g., C:\javafx-sdk-17)
    echo 3. Edit compile_and_run.bat and set JAVAFX_PATH to your JavaFX location
    echo 4. Run compile_and_run.bat instead
    echo.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Running Chatterify...
echo.

java -cp out chatterify.Main

pause
