@echo off
rem One-step runner for Windows: compiles, then opens a simple menu.
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
  echo Java is not installed. Get the free JDK at https://adoptium.net, then run this again.
  pause
  exit /b 1
)
javac -d out *.java
if errorlevel 1 ( pause & exit /b 1 )
cd out
:menu
echo.
echo Bank Account Manager
echo 1) Add, update, or delete accounts
echo 2) List all accounts
echo 3) Look up one account
echo 4) Quit
set /p choice=Choose 1-4: 
if "%choice%"=="1" java CreateBankFile
if "%choice%"=="2" java ReadBankAccountsSequentially
if "%choice%"=="3" java ReadBankAccountsRandomly
if "%choice%"=="4" exit /b 0
goto menu
