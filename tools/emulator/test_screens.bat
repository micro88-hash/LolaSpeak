@echo off
rem Opens LolaSpeak screens on the MEmu emulator for manual testing.
rem
rem Why this is needed: in offline mode the app's stored health check says onboarding is finished, so the intro
rem screens never appear on launch (not even after "pm clear"). MEmu's adb shell runs as root, so the screens can
rem be started directly.
rem
rem usage: double-click, or   tools\emulator\test_screens.bat [intro|quiz|app|install|fresh]

set DEVICE=127.0.0.1:21543
set PKG=com.lolaspeak.lolaspeak

adb connect %DEVICE% >nul

set CHOICE=%1
if not "%CHOICE%"=="" goto run

echo.
echo   1  Intro screens (7 pages, then the "Test Your English (Quiz)" screen)
echo   2  "Test Your English (Quiz)" screen only
echo   3  App normally (main screen)
echo   4  Build + install the app, then open the intro screens
echo   5  Fresh start: erase the app data (like a new install), then open the intro screens
echo.
set /p NUM=Choose 1-5:
if "%NUM%"=="1" set CHOICE=intro
if "%NUM%"=="2" set CHOICE=quiz
if "%NUM%"=="3" set CHOICE=app
if "%NUM%"=="4" set CHOICE=install
if "%NUM%"=="5" set CHOICE=fresh

:run
if "%CHOICE%"=="fresh" (
    adb -s %DEVICE% shell pm clear %PKG%
    set CHOICE=intro
)
if "%CHOICE%"=="install" (
    pushd "%~dp0..\.."
    call gradlew.bat installDebug
    popd
    set CHOICE=intro
)
adb -s %DEVICE% shell am force-stop %PKG%
if "%CHOICE%"=="intro" adb -s %DEVICE% shell am start -n %PKG%/.modules.shortonboarding.activity.ShortOnboardingActivity --ez IS_SUBSCRIBED_EXTRA true
if "%CHOICE%"=="quiz" adb -s %DEVICE% shell am start -n %PKG%/.modules.quizintro.QuizIntroActivity --es QUIZ_INTRO_NEXT LANGUAGES
if "%CHOICE%"=="app" adb -s %DEVICE% shell monkey -p %PKG% -c android.intent.category.LAUNCHER 1 >nul
if "%1"=="" pause
