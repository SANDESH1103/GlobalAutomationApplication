@echo off
REM Get the current directory (project folder)
set PROJECT_DIR=%WORKSPACE%
echo PROJECT_DIR %PROJECT_DIR%
echo ENVIRONMENT %ENVIRONMENT%
set DEST_DIR=%PROJECT_DIR%\MSWebSelenium1.0\Regression_Report\%ENVIRONMENT%\
echo DEST_DIR %DEST_DIR%

REM Define the source and destination directories relative to the project folder
set SOURCE_DIR=%PROJECT_DIR%\MSWebSelenium1.0\target\surefire-reports
echo SOURCE_DIR %SOURCE_DIR%

REM Check if testng-failed.xml exists
if exist %SOURCE_DIR%\testng-failed.xml (
    REM Remove the existing surefire-reports folder in the destination directory
    if exist %DEST_DIR%\surefire-reports (
        rmdir /S /Q %DEST_DIR%\surefire-reports
    )
    
    REM Move the surefire-reports folder to the destination directory
    move %SOURCE_DIR% %DEST_DIR%
    
    echo File moved successfully.
) else (
    echo surefire-reports folder not found.
    exit /b 1
)



