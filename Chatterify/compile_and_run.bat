@echo off
echo ========================================
echo Chatterify - Compile and Run
echo ========================================
echo.

REM Check if Java is installed
where java >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo Java is not installed or not in PATH.
    echo Please install Java 11 or higher.
    pause
    exit /b 1
)

echo Java found:
java -version
echo.

REM Set JavaFX path - Update this path to your JavaFX SDK location
set JAVAFX_PATH=%~dp0javafx-sdk\lib
set JAVAFX_MODULES=javafx.controls,javafx.fxml,javafx.graphics

REM Check if JavaFX path exists
if not exist "%JAVAFX_PATH%" (
    echo.
    echo ERROR: JavaFX SDK not found at: %JAVAFX_PATH%
    echo.
    echo Please download JavaFX SDK from: https://gluonhq.com/products/javafx/
    echo Extract it and update JAVAFX_PATH in this script.
    echo.
    pause
    exit /b 1
)

echo Compiling Java files...
echo.

REM Create output directory
if not exist "out" mkdir out

REM Compile all Java files
javac --module-path "%JAVAFX_PATH%" --add-modules %JAVAFX_MODULES% -d out -sourcepath src src\chatterify\*.java src\chatterify\data\*.java src\chatterify\network\*.java src\chatterify\games\*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo Running Chatterify...
echo.

REM Run the application
java --module-path "%JAVAFX_PATH%" --add-modules %JAVAFX_MODULES% -cp out chatterify.Main

pause
