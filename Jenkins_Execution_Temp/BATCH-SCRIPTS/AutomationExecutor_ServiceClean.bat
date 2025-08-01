@echo off

ECHO ===========STARTDATETIME==============
ECHO POSTBUILDSTARTTIME_COPYREPORT= %date%-%time%
ECHO ===========STARTDATETIME==============
REM --------------------------------  Variable Section start -------------------------------- 
	 
	set Directory=%~dp0
	set Directory=%Directory:~0,-1%
	for %%d in (%Directory:~0,-1%) do set ParentDirectory=%%~dpd
	set PROJECTFOLDER=%ParentDirectory:~0,-1%
	echo PROJECTFOLDER=%PROJECTFOLDER%
	Set tempTitle="%~1"




REM --------------------------------  Variable Section End -------------------------------- 

REM --------------------------------  MVN CMD Action Module START -------------------------------- 	
 
rem pause
cd %PROJECTFOLDER%
rem pause
 mvn clean install
rem pause
rem mvn spring-boot:run
pause

 
REM --------------------------------  MVN CMD  Action Module End  --------------------------------
