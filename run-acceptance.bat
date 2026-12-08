@echo off
rem Compiles the acceptance tests and runs them.
rem Usage: run-acceptance.bat        (stub bridge)
rem        run-acceptance.bat real   (bridge to the real system)
set BRIDGE=%1
if "%BRIDGE%"=="" set BRIDGE=stub
if not exist out mkdir out
javac -encoding UTF-8 -cp "lib/*" -d out src\test\java\projects\acceptance\*.java
if errorlevel 1 exit /b 1
java -Dbridge=%BRIDGE% -cp "out;lib/*" projects.acceptance.AcceptanceRunner
