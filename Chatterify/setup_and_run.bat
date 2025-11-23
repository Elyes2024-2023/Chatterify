@echo off
echo ========================================
echo Chatterify - Auto Setup and Run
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

REM Set JavaFX directory
set JAVAFX_DIR=javafx-sdk
set JAVAFX_PATH=%JAVAFX_DIR%\lib

REM Check if JavaFX already exists
if exist "%JAVAFX_PATH%" (
    echo JavaFX SDK found at: %JAVAFX_PATH%
    echo.
    goto compile
)

echo JavaFX SDK not found. Attempting to download...
echo.
echo NOTE: This requires PowerShell and internet connection.
echo Downloading JavaFX SDK 17.0.2 for Windows...
echo.

REM Download JavaFX using PowerShell
powershell -Command "& { [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri 'https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_windows-x64_bin-sdk.zip' -OutFile 'javafx-sdk.zip' }"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Download failed! Please download manually from:
    echo https://gluonhq.com/products/javafx/
    echo.
    echo Extract it to: %cd%\javafx-sdk
    echo Then run this script again.
    pause
    exit /b 1
)

echo.
echo Download complete! Extracting...
echo.

REM Extract using PowerShell
powershell -Command "& { Expand-Archive -Path 'javafx-sdk.zip' -DestinationPath '.' -Force }"

REM Rename the extracted folder
if exist "javafx-sdk-17.0.2" (
    move "javafx-sdk-17.0.2" "javafx-sdk"
)

REM Clean up zip file
del javafx-sdk.zip

if not exist "%JAVAFX_PATH%" (
    echo.
    echo Extraction failed! Please extract manually.
    pause
    exit /b 1
)

echo.
echo JavaFX SDK setup complete!
echo.

:compile
echo ========================================
echo Compiling Java files...
echo ========================================
echo.

REM Create output directory
if not exist "out" mkdir out

REM Compile all Java files
javac -encoding UTF-8 --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.graphics -d out -sourcepath src src\chatterify\*.java src\chatterify\data\*.java src\chatterify\network\*.java src\chatterify\games\*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo ========================================
echo Running Chatterify...
echo ========================================
echo.

REM Run the application
java --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.graphics -cp out chatterify.Main

pause
