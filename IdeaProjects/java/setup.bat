@echo off
echo =========================================
echo CUSTOMER LOYALTY POINTS SYSTEM - SETUP
echo =========================================
echo.

REM Check if MySQL is installed
where mysql >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: MySQL is not installed or not in PATH
    echo Please install MySQL 8.0+ from https://dev.mysql.com/downloads/mysql/
    echo Then add MySQL bin folder to your system PATH
    pause
    exit /b 1
)

echo MySQL found. Creating database...
echo.

REM Create the database
mysql -u root -proot -e "CREATE DATABASE IF NOT EXISTS loyalty_db; USE loyalty_db; SHOW TABLES;" 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Could not connect to MySQL with credentials root:root
    echo Please make sure MySQL is running and credentials are correct
    echo.
    echo To set MySQL password to 'root', run:
    echo   mysql -u root -e "ALTER USER 'root'^@'localhost' IDENTIFIED BY 'root';"
    pause
    exit /b 1
)

echo.
echo ✓ Database setup complete!
echo.
echo Next steps:
echo 1. Open two terminals
echo 2. In Terminal 1, run: mvn spring-boot:run
echo 3. In Terminal 2, navigate to frontend folder and run: python -m http.server 8000
echo 4. Open browser and go to: http://localhost:8000
echo.
pause

