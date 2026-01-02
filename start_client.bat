@echo off
cd /d "%~dp0"
echo Starting Client...
java -cp bin controllers.GameClientController
pause
