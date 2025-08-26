@echo off
where gradle >nul 2>nul
if %ERRORLEVEL%==0 ( gradle build ) else ( echo Install Gradle or run: gradle wrapper && .\gradlew build & exit /b 1 )
