@echo off
ECHO ===========STARDATETTIME==============
ECHO PRIBUILDSTARTTIME_CLEANSCREENSHOT= %date%-%time%
ECHO ===========STARTDATETIME==============
 
REM ===================================================================
REM THIS SCRIPT Delete ALREADY EXIST SCREENSHOTS folder EVEN if IT IS ALREADY CLEARED BY EARLIER SCRIPT FOR INDIVIDULA EXECUTION BY JENKINS
REM ===================================================================

REM --------------------------------  Variable Section start -------------------------------- 
	set Directory=%~dp0
	set Directory=%Directory:~0,-1%
	for %%d in (%Directory:~0,-1%) do set ParentDirectory=%%~dpd
	set PROJECTFOLDER=%ParentDirectory:~0,-1%
	echo PROJECTFOLDER=%PROJECTFOLDER%
 
	SET src_folder=%PROJECTFOLDER%\SCREENSHOTS
	SET tar_folder=%PROJECTFOLDER%-Screenshots\A_Reports\SCRABBED-SCREENSHOTS

ECHO src_folder=%src_folder%
ECHO tar_folder=%tar_folder%
REM pause
ECHO Closing Opened Excel files if Exist any
tasklist /fi "imagename eq Excel.exe" |find ":" > nul
if errorlevel 1 taskkill /f /im "Excel.exe"


REM --------------------------------  Variable Section End --------------------------------

REM ---------------- Move ScreenShot Folder Action Module START ------------ 
echo src_folder %src_folder%
echo tar_folder %tar_folder%
 
rem for /f %%a IN ('dir "%src_folder%"  /b') do move /-Y %src_folder%\%%a %tar_folder% 
IF EXIST %src_folder% (del /Q  %src_folder% ) ELSE (echo Source folder %src_folder% doesn't exist)  
IF EXIST %src_folder% (rd /Q /s  %src_folder% ) ELSE (echo Source folder %src_folder% doesn't exist)  
rem  IF EXIST %src_folder% ( IF EXIST %tar_folder% (ROBOCOPY %src_folder% %tar_folder% /E /IS ) ELSE (echo Targetfolder %tar_folder% doesn't exist) ) ELSE ( echo Sourcefolder %src_folder% doesn't exist)
rem rd /Q /s  %src_folder%
REM ---------------- Move ScreenShot Folder Action Module Action Module End--------------- 
 
REM ----------------  Delete test-output File Action Module START ---------------------------- 
rem Set SourceFolder=%PROJECTFOLDER%\target\surefire-reports\emailable-report.html

Set TESTOUTPUTFILE=%PROJECTFOLDER%\test-output\emailable-report.html
rem Del "%TESTOUTPUTFILE%" 
IF EXIST %TESTOUTPUTFILE% (del /Q  %TESTOUTPUTFILE% ) ELSE (echo folder %TESTOUTPUTFILE% doesn't exist)

REM ---------------- Delete test-output File Action Module End-------------------------------- 


rem    pause

exit