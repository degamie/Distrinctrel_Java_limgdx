@echo off
setlocal
cd /d "%~dp0"
call gradlew.bat :lwjgl3:dist
if errorlevel 1 (
  echo.
  echo Districtrel build failed. Review the Gradle error above.
  exit /b %errorlevel%
)
echo.
echo Build complete: lwjgl3\build\libs\Districtrel-1.0.0.jar
endlocal
