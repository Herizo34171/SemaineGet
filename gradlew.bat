@rem Gradle startup script for Windows
@if "%DEBUG%"=="" @echo off
set GRADLE_HOME=C:\gradle\gradle-8.4
set PATH=%GRADLE_HOME%\bin;%PATH%
gradle %*