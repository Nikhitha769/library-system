@echo off
echo Building Library Management System...
echo.

REM Create directories
if not exist "bin" mkdir bin
if not exist "dist" mkdir dist
if not exist "logs" mkdir logs

REM Compile Java files
echo Compiling Java files...
javac -d bin -cp "src\main\java" src\main\java\library\*.java

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!

REM Create manifest file
echo Creating manifest file...
echo Main-Class: library.Main > manifest.mf
echo Class-Path: . >> manifest.mf

REM Create JAR file
echo Creating JAR file...
jar cvfm dist\LibraryManagementSystem.jar manifest.mf -C bin .

if %ERRORLEVEL% neq 0 (
    echo JAR creation failed!
    pause
    exit /b 1
)

REM Copy resources and data
echo Copying resources and data files...
xcopy /E /I /Y "src\resources" "dist\resources"
xcopy /E /I /Y "data" "dist\data"

REM Create run script
echo Creating run script...
echo @echo off > dist\run.bat
echo echo Starting Library Management System... >> dist\run.bat
echo java -jar LibraryManagementSystem.jar >> dist\run.bat
echo pause >> dist\run.bat

REM Clean up
del manifest.mf

echo.
echo Build completed successfully!
echo JAR file: dist\LibraryManagementSystem.jar
echo Run script: dist\run.bat
echo.
pause
