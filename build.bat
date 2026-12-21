@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion
cd /d "%~dp0"

set "JAVAC="
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" set "JAVAC=%JAVA_HOME%\bin\javac.exe"
if not defined JAVAC for /f "delims=" %%i in ('where javac 2^>nul') do if not defined JAVAC set "JAVAC=%%i"
if not defined JAVAC for /d %%d in ("C:\Program Files\Java\jdk-*") do if not defined JAVAC if exist "%%d\bin\javac.exe" set "JAVAC=%%d\bin\javac.exe"
if not defined JAVAC (
    echo 未找到 JDK：请安装 JDK 21 并配置 JAVA_HOME，或确保 javac 位于 PATH 中。
    pause
    exit /b 1
)

echo 使用编译器：%JAVAC%
if not exist out mkdir out
if exist out\sources.txt del /q out\sources.txt
dir /s /b src\*.java > out\sources.txt
"%JAVAC%" -encoding UTF-8 -cp "lib\*" -d out @out\sources.txt
if errorlevel 1 (
    echo.
    echo [构建失败] 请检查上方编译错误信息。
    pause
    exit /b 1
)
echo.
echo [构建成功] 字节码已输出到 out 目录，运行 run.bat 即可启动程序。
pause
