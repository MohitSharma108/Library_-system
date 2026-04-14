@echo off
setlocal
cd /d "%~dp0"
set JAR=mysql-connector-j-9.6.0 - Copy\mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar

echo Compiling Java sources...
javac -cp .;"%JAR%" *.java
if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)

echo Running Main...
java -cp .;"%JAR%" Main

pause
endlocal
