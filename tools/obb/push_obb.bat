@echo off
rem Installs the OBB (models + images) on the connected device / emulator.
rem   tools\obb\push_obb.bat [adb serial, e.g. 127.0.0.1:21543]
rem Build it first:  gradlew :app:packageObb
setlocal
set PKG=com.lolaspeak.lolaspeak
set OBB_DIR=%~dp0..\..\obb\build
if not "%~1"=="" set ADB_SERIAL=-s %~1

set FOUND=
for %%F in ("%OBB_DIR%\main.*.%PKG%.obb") do set FOUND=%%F
if "%FOUND%"=="" (
  echo No OBB in %OBB_DIR% - run: gradlew :app:packageObb
  exit /b 1
)
for %%F in ("%FOUND%") do set NAME=%%~nxF

echo Pushing %NAME% ...
adb %ADB_SERIAL% shell mkdir -p /sdcard/Android/obb/%PKG%
adb %ADB_SERIAL% push "%FOUND%" /sdcard/Android/obb/%PKG%/%NAME%
adb %ADB_SERIAL% shell ls -l /sdcard/Android/obb/%PKG%/
endlocal
