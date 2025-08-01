@echo off
ECHO ===========STARDATETTIME==============
ECHO POMXML_COMMANDLINE_EXECUTION= %date%-%time%
ECHO ===========STARTDATETIME==============
 
REM ===================================================================
REM THIS SCRIPT POMXML_COMMANDLINE_EXECUTION FOR INDIVIDUAL EXECUTION BY SCHEDULAR
REM ===================================================================

REM --------------------------------  Variable Section start -------------------------------- 
	set Directory=%~dp0
	set Directory=%Directory:~0,-1%
	for %%d in (%Directory:~0,-1%) do set ParentDirectory=%%~dpd
	set PROJECTFOLDER=%ParentDirectory:~0,-1%
	echo PROJECTFOLDER=%PROJECTFOLDER%
 
	SET src_folder=%PROJECTFOLDER%
	SET tar_folder=%PROJECTFOLDER%-Screenshots\A_Reports\SCRABBED-SCREENSHOTS

SET FINAL_Execution=%src_folder%\pom.xml


ECHO src_folder=%src_folder%
ECHO tar_folder=%tar_folder%
ECHO FINAL_Execution=%FINAL_Execution% 
 
REM --------------------------------  Variable Section End --------------------------------

REM ---------------- PRE EXECUTION SECTION START ------------ 
CALL SLEEPTIME 10


Call PREBUILD-CleanScreenShots.bat


CALL SLEEPTIME 10
  
REM ---------------- PRE EXECUTION SECTION END------------ 

REM ---------------- EXECUTION SECTION START ------------ 
 
ECHO Executing...  mvn install -f %FINAL_Execution%
CALL mvn install -f %FINAL_Execution%

REM ---------------- EXECUTION SECTION END------------ 

CALL SLEEPTIME 20


CALL SCHEDULAR_POMXML_POSTBUILD-CopyReportesToServer.bat USA
  
rem    pause

exit