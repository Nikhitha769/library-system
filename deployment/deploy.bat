@echo off
echo Deploying Library Management System...
echo.

REM Create deployment directory
if not exist "deploy" mkdir deploy

REM Copy compiled classes
if not exist "bin" (
    echo Compiling Java files first...
    javac -d bin src\main\java\library\*.java
)

REM Copy all necessary files to deploy directory
echo Creating deployment package...
xcopy /E /I /Y "bin" "deploy\bin"
xcopy /E /I /Y "src\resources" "deploy\resources"
xcopy /E /I /Y "data" "deploy\data"

REM Create run script
echo @echo off > deploy\run.bat
echo echo Starting Library Management System... >> deploy\run.bat
echo java -cp bin library.Main >> deploy\run.bat
echo pause >> deploy\run.bat

REM Create README
echo Library Management System - Deployment Package > deploy\README.txt
echo. >> deploy\README.txt
echo To run the application: >> deploy\README.txt
echo 1. Double-click run.bat >> deploy\README.txt
echo 2. Or run from command line: java -cp bin library.Main >> deploy\README.txt
echo. >> deploy\README.txt
echo Requirements: Java 11 or higher >> deploy\README.txt

echo.
echo Deployment completed successfully!
echo Package location: deploy\
echo Run script: deploy\run.bat
echo.
pause
