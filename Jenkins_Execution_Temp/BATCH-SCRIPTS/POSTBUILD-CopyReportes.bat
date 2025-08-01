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
	
 
 	Echo tempTitle=%tempTitle%

	if %tempTitle% EQU "" (
				echo Empty Parameter
				Set JobTitle=DefaultAutomationJob_CHK_CP
			   ) else  (
				echo Parameter=%tempTitle%
				Set JobTitle=%~1
			   )	 
  			ECHO JobTitle=%JobTitle%
 
rem pause 
 
SET PARA1=_%JobTitle%
ECHO PARA1=%PARA1%


setlocal
for /f %%I in ('wmic os get localdatetime /format:list ^| find "="') do set "%%I"


	set "YYYY=%localdatetime:~0,4%"
	set /a "MM=1%localdatetime:~4,2% - 100"
	set MM2=%localdatetime:~4,2%
	set "DD=%localdatetime:~6,2%"

	set HH1=%localdatetime:~8,2%
	set Min1=%localdatetime:~10,2%
	set Sec1=%localdatetime:~12,2%

	for /f "tokens=%MM%" %%I in ("JAN FEB MAR APR MAY JUN JUL AUG SEP OCT NOV DEC") do set "month=%%I"

	set FinalDateStamp=%DD%-%month%-%YYYY%-%HH1%-%Min1%-%Sec1%
	set DateStamp_MMYYYY=%MM2%%YYYY%
	set DateStamp_MMDDYYYY=%MM2%%DD%%YYYY%
	Set SourceFolder=%PROJECTFOLDER%\target\surefire-reports\emailable-report.html
	Set DestinationFolder=%PROJECTFOLDER%-Screenshots\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\
	Set DestinationFolderSecond=I:\Information Technology\Common\QA-REPORTS\SharedDocs\WebAutomation\Reports\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\

	Set DestinationFolderSecond=\\syxcorp.net\na-shares\Information Technology\Common\QA-REPORTS\SharedDocs\WebAutomation\Reports\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\



echo MM2=%MM2% 
echo localdatetime=%localdatetime:~0,14%  
echo FinalDateStamp=%FinalDateStamp%
echo SourceFolder="%SourceFolder%"
echo DestinationFolder="%DestinationFolder%"
echo JobTitlepg=%JobTitle%
rem pause 
 
if not exist "%DestinationFolder%" (
echo Creating Destination Folder path... "%DestinationFolder%" 
MD "%DestinationFolder%"  
echo Destination Folder path Created !!!
) ELSE (
echo p============================ FolderPath already Exist... "%DestinationFolder%"
rem pause 
)

echo pp
  rem net use I: \\syxcorp.net\na-shares /persistent:yes /user:psanyasi aniraj22@@
   Subst I: \\syxcorp.net\na-shares
echo s MD
rem pause 

if not exist "%DestinationFolderSecond%" (
echo Creating Destination FolderSecond path... "%DestinationFolderSecond%" 
MD "%DestinationFolderSecond%"  
echo DestinationFolderSecond Folder path Created !!!
) ELSE (
echo s ============================= DestinationFolderSecond already Exist... "%DestinationFolderSecond%"
rem pause 
)


REM --------------------------------  Variable Section End -------------------------------- 

REM --------------------------------  Copy & Rename Action Module START -------------------------------- 	
 
echo Copying file to Project folder...  
echo PGP1 FirstCopy= copy /Y   "%SourceFolder%" "%DestinationFolder%%JobTitle%_%FinalDateStamp%_emailable-report.html"
copy /Y   "%SourceFolder%" "%DestinationFolder%%JobTitle%_%FinalDateStamp%_emailable-report.html"

echo PGP2  Copying file to Server folder for analysis purpose incase any Failurer occures in report generation... 
echo PGP3 SecondCopy= copy /Y   "%SourceFolder%" "%DestinationFolderSecond%%JobTitle%_%FinalDateStamp%_emailable-report.html"
rem pause 
copy /Y   "%SourceFolder%" "%DestinationFolderSecond%%JobTitle%_%FinalDateStamp%_emailable-report.html"
echo PGP3 Final copy done =====
  rem  pause
rem ROBOCOPY %SourceFolder% "%DestinationFolderSecond% %JobTitle%_%FinalDateStamp%_emailable-report.html"
 

 
REM --------------------------------  Copy & Rename Action Module End  --------------------------------
