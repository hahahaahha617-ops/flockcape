@echo off
setlocal enabledelayedexpansion

echo ============================================
echo   Swexity Capes Mod - Multi-Version Builder
echo ============================================
echo.

set "ROOT_DIR=%~dp0"
set "OUTPUT_DIR=%ROOT_DIR%output"

if not exist "%OUTPUT_DIR%" mkdir "%OUTPUT_DIR%"

echo Checking for Gradle Wrapper...
if not exist "%ROOT_DIR%gradle\wrapper\gradle-wrapper.jar" (
    echo [ERROR] gradle-wrapper.jar nicht gefunden!
    echo Bitte ausfuehren: gradle wrapper --gradle-version 8.8
    pause
    exit /b 1
)

for %%V in (1.21.1 1.21.2 1.21.3 1.21.4 1.21.11) do (
    echo.
    echo ============================================
    echo   Building for Minecraft %%V
    echo ============================================

    rem Combine base properties + version-specific properties
    copy /y "%ROOT_DIR%gradle.base.properties" "%ROOT_DIR%gradle.properties" >nul
    type "%ROOT_DIR%versions\%%V\gradle.properties" >> "%ROOT_DIR%gradle.properties"

    echo Building...
    call "%ROOT_DIR%gradlew.bat" clean build --no-daemon -q

    if !ERRORLEVEL! equ 0 (
        echo [OK] Build erfolgreich fuer %%V

        for %%F in ("%ROOT_DIR%build\libs\swexity-capes-*.jar") do (
            set "FNAME=%%~nxF"
            if "!FNAME:sources=!"=="!FNAME!" (
                copy /y "%%F" "%OUTPUT_DIR%\swexity-capes-%%V.jar" >nul
                echo [OK] Gespeichert: output\swexity-capes-%%V.jar
            )
        )
    ) else (
        echo [FEHLER] Build fehlgeschlagen fuer %%V
    )
)

rem Restore default gradle.properties (1.21.1)
copy /y "%ROOT_DIR%gradle.base.properties" "%ROOT_DIR%gradle.properties" >nul
type "%ROOT_DIR%versions\1.21.1\gradle.properties" >> "%ROOT_DIR%gradle.properties"

echo.
echo ============================================
echo   Fertig! Alle JARs im output\ Ordner:
echo ============================================
dir "%OUTPUT_DIR%\*.jar" 2>nul
echo.
pause
