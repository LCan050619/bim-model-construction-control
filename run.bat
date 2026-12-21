@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion
cd /d "%~dp0"

if not exist "out\com\twh\liandong\Main.class" (
    echo 未找到编译结果 out 目录，请先运行 build.bat。
    pause
    exit /b 1
)

set "JAVA="
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"
if not defined JAVA for /f "delims=" %%i in ('where java 2^>nul') do if not defined JAVA set "JAVA=%%i"
if not defined JAVA for /d %%d in ("C:\Program Files\Java\jdk-*") do if not defined JAVA if exist "%%d\bin\java.exe" set "JAVA=%%d\bin\java.exe"
if not defined JAVA (
    echo 未找到 Java 运行环境：请安装 JDK 21 并配置 JAVA_HOME，或确保 java 位于 PATH 中。
    pause
    exit /b 1
)

"%JAVA%" -Dfile.encoding=UTF-8 -cp "out;lib/*" com.twh.liandong.Main
pause
