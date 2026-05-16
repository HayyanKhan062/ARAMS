@echo off

:: ─────────────────────────────────────────────
::  ARAMS - Animal Rescue & Adoption System
::  Build & Run Script - Windows
:: ─────────────────────────────────────────────

:: Automatically get the directory this script is in
set SCRIPT_DIR=%~dp0

:: Paths
set SRC=%SCRIPT_DIR%src
set LIB=%SCRIPT_DIR%lib\ojdbc11.jar
set OUT=%SCRIPT_DIR%out

:: ── Step 1: Create output folder if it doesn't exist
echo.
echo  Setting up output directory...
if not exist "%OUT%" mkdir "%OUT%"

:: ── Step 2: Collect ALL .java files into a temp list
echo  Collecting source files...
dir /s /b "%SRC%\*.java" > "%SCRIPT_DIR%sources.txt"

:: ── Step 3: Compile ALL at once
echo  Compiling sources...
javac -cp "%LIB%" -d "%OUT%" @"%SCRIPT_DIR%sources.txt"

:: ── Step 4: Clean up temp file
del "%SCRIPT_DIR%sources.txt"

:: ── Step 5: Check compilation result
if %errorlevel% neq 0 (
    echo.
    echo  Compilation FAILED. Fix the errors above and try again.
    echo.
    pause
    exit /b 1
)

echo  Compilation SUCCESS.

:: ─────────────────────────────────────────────
::  Ask user which version to run
:: ─────────────────────────────────────────────

echo.
echo  ========================================
echo    ARAMS - Animal Rescue ^& Adoption
echo  ========================================
echo.
echo    Which version do you want to run?
echo.
echo    [1]  Console
echo    [2]  GUI
echo.
set /p CHOICE="  Enter your choice (1 or 2): "

if "%CHOICE%"=="1" goto RUN_CONSOLE
if "%CHOICE%"=="2" goto RUN_GUI

echo.
echo  Invalid choice. Please enter 1 or 2.
echo.
pause
exit /b 1

:: ── Run Console
:RUN_CONSOLE
echo.
echo  Starting ARAMS Console...
echo  ========================================
echo.
java -cp "%OUT%;%LIB%" console.Main
goto END

:: ── Run GUI
:RUN_GUI
echo.
echo  Starting ARAMS GUI...
echo  ========================================
echo.
java -cp "%OUT%;%LIB%" gui.Main
goto END

:END
echo.
pause