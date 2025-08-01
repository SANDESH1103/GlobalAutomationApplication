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

rem go 2 levels up 
for %%I in ("%Directory%\..\..") do set "root=%%~fI"
set MAINFOlDER=%root%
 
	Set tempTitle="%~1"
 	Echo tempTitle=%tempTitle%

	if %tempTitle% EQU "" (
				echo Empty Parameter
				Set JobTitle=DefaultAutomationJob_CHK_Default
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
	echo  MAINFOlDER=%MAINFOlDER%
	rem pause

	set FinalDateStamp=%DD%-%month%-%YYYY%-%HH1%-%Min1%-%Sec1%
	set DateStamp_MMYYYY=%MM2%%YYYY%
	set DateStamp_MMDDYYYY=%MM2%%DD%%YYYY%

 echo   DateStamp_MMDDYYYY=%DateStamp_MMDDYYYY%

	Set RandomString=Extra%PARA1%_%DateStamp_MMDDYYYY%

	echo RandomString111= %RandomString%
rem pause 
	rem Set SRCFolderScreenshots=%PROJECTFOLDER%\SCREENSHOTS\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\%DateStamp_MMDDYYYY%-LOCALEXECUTION\*.*
 	REM Set DestinationFolderSecond=I:\Information Technology\Common\QA-REPORTS\Reports%YYYY%\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\
	rem Set DestServerFolderMain=\\syxcorp.net\na-shares\Information Technology\Common\QA-REPORTS\Reports%YYYY%

	Set SRCFolder=%PROJECTFOLDER%-SCREENSHOTS\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\*.*
	Set SRCFolderScreenshots=%PROJECTFOLDER%\SCREENSHOTS\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\*.*
	Set SRCFolderReportFile=%PROJECTFOLDER%\target\surefire-reports\emailable-report.html

	Set DestServerFolderMain=I:\Information Technology\Common\QA-REPORTS\Reports%YYYY%
	Set DestActualServerFolder=%DestServerFolderMain%\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\
	Set DestProjFolderForReports=%PROJECTFOLDER%-SCREENSHOTS\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\
	Set DestSourceFolderForEMAILUpload=%PROJECTFOLDER%-SCREENSHOTS\%DateStamp_MMYYYY%\%DateStamp_MMDDYYYY%\


echo Directory=%Directory%
echo %MAINFOlDER%
echo localdatetime=%localdatetime:~0,14%  
echo FinalDateStamp=%FinalDateStamp%
echo SRCFolder="%SRCFolder%"
rem echo DestinationFolder="%DestinationFolder%"
echo JobTitlepg=%JobTitle%
ECHO DestActualServerFolder=%DestActualServerFolder% 
rem    pause 
 if not exist "%DestActualServerFolder%" (
echo Creating Destination FolderSecond path... "%DestActualServerFolder%" 
MD "%DestActualServerFolder%"
echo DestActualServerFolder Folder path Created !!!
) ELSE (
echo s ============================= DestActualServerFolder already Exist... "%DestActualServerFolder%"

rem echo RandomString= %RandomString%
rem set DestActualServerFolder=%DestActualServerFolder%\%RandomString%
rem ECHO creating new folder....p         %DestActualServerFolder%%RandomString%\
rem MD "%DestActualServerFolder%"
rem MD "%DestActualServerFolder%%RandomString%\"
rem rem  pause 
)
REM --------------------------------  Variable Section End -------------------------------- 
REM --------------------------------  Copy & Rename Action Module START --------------------------------
echo Copying files to Server folder for analysis purpose incase any Failurer occures in report generation... 
rem echo SecondCopy= copy /Y   "%SRCFolderScreenshots%" "%DestActualServerFolder%" /s/e/h/q
rem   pause
net use %DestServerFolderMain%   
rem /user:industrial\psanyasi / 
 
rem xcopy   "%SRCFolderReportFile%" "%SRCFolderScreenshots%"
REM xcopy   "%SRCFolderReportFile%" "%DestActualServerFolder%"
REM echo xcopy   "%SRCFolderReportFile%" "%DestActualServerFolder%"
REM pause

rem xcopy   "%SRCFolderReportFile%" "%DestProjFolderForReports%"
rem echo xcopy   "%SRCFolderReportFile%" "%DestProjFolderForReports%"

rem copy /Y "%SRCFolderReportFile%" "%DestProjFolderForReports%" 
rem net use x: /delete /yes
rem Xcopy /Y/S  "%SRCFolder%" "%DestActualServerFolder%"

rem ======================New Code from here 12 Oct 2022 parag Sanyasi
echo  PG1 Execuing ... xcopy "%SRCFolderScreenshots%" "%DestActualServerFolder%" /E /H /C /I /Y
xcopy "%SRCFolderScreenshots%" "%DestActualServerFolder%" /E /H /C /I /Y 

rem  pause

echo  PG2 Execuing.... copy /Y "%SRCFolderReportFile%" "%DestProjFolderForReports%%JobTitle%_%FinalDateStamp%_emailable-report.html"
copy /Y "%SRCFolderReportFile%" "%DestProjFolderForReports%%JobTitle%_%FinalDateStamp%_emailable-report.html"

rem pause
ECHO PARAGSANYASI copying to workspace 
echo copy /Y "%SRCFolderReportFile%" "%DestSourceFolderForEMAILUpload%\emailable-report.html"

echo PG3 Execuing...  copy /Y "%SRCFolderReportFile%" "%DestActualServerFolder%%JobTitle%_%FinalDateStamp%_emailable-report.html"
copy /Y "%SRCFolderReportFile%" "%DestActualServerFolder%%JobTitle%_%FinalDateStamp%_emailable-report.html"

rem pause
echo Final copy done =====
rem     pause
REM --------------------------------  Copy & Rename Action Module End  --------------------------------
