@echo off
ECHO ===========STARTDATETIME==============
ECHO PRIBUILDSTARTTIME_CLEANSCREENSHOT= %date%-%time%
ECHO ===========STARTDATETIME==============
REM ===================================================================
REM THIS SCRIPT CLEAN THE TEMP FOLDER, KILL CHROMEDRIVERS.EXE, and  CHROME BROWSER EXE, TESTOUPT FILE AND MOVE ALREADY EXIST SCREENSHOTS
REM ===================================================================
REM --------------------------------  Variable Section start -------------------------------- 
	set Directory=%~dp0
	set Directory=%Directory:~0,-1%
	for %%d in (%Directory:~0,-1%) do set ParentDirectory=%%~dpd
	set PROJECTFOLDER=%ParentDirectory:~0,-1%
	echo PROJECTFOLDER=%PROJECTFOLDER%
REM --------------------------------  Variable Section End --------------------------------

echo Deleting ChromeDriver.exe and ChromeDriver
@echo off
rem   just kills stray local chromedriver.exe & chrome.exe instances.
rem   useful if you are trying to clean your project

ECHO Closing Chrome Browser if any	
   rem taskkill /im chromedriver.exe /f
   rem taskkill /im chrome.exe /f 
  rem  taskkill /im firefox.exe /f 
    rem taskkill /im iexplore.exe /f 

ECHO Closing Opened Excel files if Exist any
tasklist /fi "imagename eq Excel.exe" |find ":" > nul
if errorlevel 1 taskkill /f /im "Excel.exe"

echo Deleting Temp Files from %temp%
cd %temp%
for /d %%D in (*) do rd /s /q "%%D"
del /f /q *

@echo off
echo Deleting Temp Files from %windir%
cd %windir%
cd temp
for /d %%D in (*) do rd /s /q "%%D"
del /f /q *

REM ----------------  Delete test-output File Action Module START ---------------------------- 
rem Set SourceFolder=%PROJECTFOLDER%\target\surefire-reports\emailable-report.html

Set TESTOUTPUTFILE=%PROJECTFOLDER%\test-output\emailable-report.html
Del "%TESTOUTPUTFILE%" 

REM ---------------- Delete test-output File Action Module End-------------------------------- 


REM ---------------- Delete ProjectFolder's Always.html Files Action Module START ------------ Can Remove

Set DeleteAlwaysFiles=%PROJECTFOLDER%\Always-*.html
Del "%DeleteAlwaysFiles%" 

Set DeleteSuccessFiles=%PROJECTFOLDER%\Success-*.html
Del "%DeleteSuccessFiles%" 

REM ---------------- Delete ProjectFolder's Always.html Files Action Module End--------------- Can Remove


 
 
REM ---------------- Move ScreenShot Folder Action Module START ------------  
REM ===================================================================
REM THIS SCRIPT Delete ALREADY EXIST SCREENSHOTS folder EVEN if IT IS ALREADY CLEARED BY EARLIER SCRIPT FOR INDIVIDUAL EXECUTION BY JENKINS
REM ===================================================================

SET src_folder=%PROJECTFOLDER%\SCREENSHOTS
SET tar_folder=%PROJECTFOLDER%-Screenshots\A_Reports\SCRABBED-SCREENSHOTS
rem echo src_folder %src_folder%
rem echo tar_folder %tar_folder%
rem for /f %%a IN ('dir "%src_folder%"  /b') do move /-Y %src_folder%\%%a %tar_folder%  
rem IF EXIST %tar_folder% (ROBOCOPY %src_folder% %tar_folder% /E /IS /MOVE) ELSE (MOVE /Y %src_folder% %tar_folder%)
rem rd /Q /s  %src_folder%
REM ---------------- Move ScreenShot Folder Action Module Action Module End--------------- 


rem PAUSE

exit