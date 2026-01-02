@echo off
cd /d "%~dp0"
echo Starting Server...
java -cp bin controllers.ServerController
pause
