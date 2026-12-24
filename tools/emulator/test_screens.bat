@echo off
rem Opens LolaSpeak screens on the MEmu emulator for manual testing.
rem
rem The first-run flow: intro pages (the welcome screen "Get Started" is skipped) -> questionnaire
rem ("What's your English level?" ...) -> level check ("Welcome! Let's confirm your level", 9 questions,
rem "Your level is set") -> "What you can expect" -> main screen. In offline mode the intro pages show at every
rem launch until they are passed. MEmu's adb shell runs as root, so single screens can be started directly.
rem
rem usage: double-click, or   tools\emulator\test_screens.bat [fresh|welcome|intro|questionnaire|levelcheck|app|install]

set DEVICE=127.0.0.1:21543
set PKG=com.lolaspeak.lolaspeak

adb connect %DEVICE% >nul

set CHOICE=%1
if not "%CHOICE%"=="" goto run

echo.
echo   1  Fresh start: erase the app data (like a new install), then launch the app (whole first-run flow)
echo   2  Welcome screen ("Get Started"; not part of the flow any more)
echo   3  Intro pages
echo   4  Questionnaire ("What's your English level?" ...)
echo   5  Level check ("Welcome! Let's confirm your level")
echo   6  App normally
echo   7  Build + install the app, then a fresh start
echo.
set /p NUM=Choose 1-7:
if "%NUM%"=="1" set CHOICE=fresh
if "%NUM%"=="2" set CHOICE=welcome
if "%NUM%"=="3" set CHOICE=intro
if "%NUM%"=="4" set CHOICE=questionnaire
if "%NUM%"=="5" set CHOICE=levelcheck
if "%NUM%"=="6" set CHOICE=app
if "%NUM%"=="7" set CHOICE=install

:run
if "%CHOICE%"=="install" (
    pushd "%~dp0..\.."
    call gradlew.bat installDebug
    popd
    set CHOICE=fresh
)
if "%CHOICE%"=="fresh" (
    adb -s %DEVICE% shell pm clear %PKG%
    set CHOICE=app
)
adb -s %DEVICE% shell am force-stop %PKG%
if "%CHOICE%"=="welcome" adb -s %DEVICE% shell am start -n %PKG%/.modules.getstarted.activity.GetStartedActivity
if "%CHOICE%"=="intro" adb -s %DEVICE% shell am start -n %PKG%/.modules.shortonboarding.activity.ShortOnboardingActivity --ez IS_SUBSCRIBED_EXTRA true
if "%CHOICE%"=="questionnaire" adb -s %DEVICE% shell am start -n %PKG%/.modules.firstlaunch.activity.FirstLaunchActivity
if "%CHOICE%"=="levelcheck" adb -s %DEVICE% shell am start -n %PKG%/.modules.levelcheck.LevelCheckActivity --es USER_LEVEL_EXTRA INTERMEDIATE --ef ENGAGEMENT_RATE_EXTRA 0.5
if "%CHOICE%"=="app" adb -s %DEVICE% shell monkey -p %PKG% -c android.intent.category.LAUNCHER 1 >nul
if "%1"=="" pause
