@echo off
setlocal
set APP_HOME=%~dp0
if exist "%APP_HOME%gradle-wrapper.jar" (
  java -classpath "%APP_HOME%gradle-wrapper.jar;%APP_HOME%gradle-wrapper-shared.jar" org.gradle.wrapper.GradleWrapperMain %*
)
if errorlevel 1 (
  if exist "%USERPROFILE%\.gradle\wrapper\dists\gradle-9.2.0-bin\11i5gvueggl8a5cioxuftxrik\gradle-9.2.0\bin\gradle.bat" (
    call "%USERPROFILE%\.gradle\wrapper\dists\gradle-9.2.0-bin\11i5gvueggl8a5cioxuftxrik\gradle-9.2.0\bin\gradle.bat" %*
  ) else (
    echo Gradle is required. Open the project in Android Studio to download it.
    exit /b 1
  )
)
