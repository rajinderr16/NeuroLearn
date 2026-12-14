@echo off
cd /d "%~dp0"
if not defined NEUROLEARN_DB_PASSWORD set /p "NEUROLEARN_DB_PASSWORD=MySQL root password: "
if not exist target\classes mkdir target\classes
javac -encoding UTF-8 --release 17 -d target\classes src\main\java\com\neurolearn\*.java
if errorlevel 1 exit /b 1
java -cp "target\classes;mysql-connector-j-26.10.0.jar" com.neurolearn.Main
