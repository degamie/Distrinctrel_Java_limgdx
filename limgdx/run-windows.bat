@echo off
setlocal
cd /d "%~dp0"
call gradlew.bat :lwjgl3:run
if errorlevel 1 (
  echo.
  echo Districtrel could not be started. Review the Gradle error above.
  exit /b %errorlevel%
)
endlocal
