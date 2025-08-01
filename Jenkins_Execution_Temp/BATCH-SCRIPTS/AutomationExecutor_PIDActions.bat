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
 

rem ==============================

REM --------------------------------  Variable Section End -------------------------------- 

REM --------------------------------  MVN CMD Action Module START -------------------------------- 	
 
 
setlocal enabledelayedexpansion

REM Get the current user name
for /f %%u in ('whoami') do set CURRENT_USER=%%u

:kill_loop
REM Identify PIDs created by the current user for mvn spring-boot:run

for /f "tokens=2" %%a in ('tasklist /FI "IMAGENAME eq java.exe" /FI "USERNAME eq %CURRENT_USER%" /NH') do (
    set PROCESS_PID=%%a
    goto :found_pid
)

echo No processes found.
goto :eof

:found_pid
REM Find the PIDs associated with the process name
echo PIDs for process java.exe:
for /f "tokens=2" %%b in ('tasklist /FI "IMAGENAME eq java.exe" /FI "USERNAME eq %CURRENT_USER%" /NH') do (
    REM Exclude PIDs used by Jenkins
    set "EXCLUDE_PID=false"
    for /f %%c in ('echo %%b ^| findstr /i /c:"C:\Program Files (x86)\Jenkins\jre\bin"') do (
        set "EXCLUDE_PID=true"
    )

    REM Display the PID if it is not excluded
    if "!EXCLUDE_PID!"=="false" (
        echo pid= %%b
    )
)

REM Prompt user for action
set /p ACTION=Enter action (1: Kill, 2: Refresh, 3: Search_By_PortID, 4: KIll_ALL_SERVICES, q: Quit): 

REM Check user action
if /I "%ACTION%"=="q" goto :eof
if /I "%ACTION%"=="2" goto :refresh_list
if /I "%ACTION%"=="3" goto :search_by_port
if /I "%ACTION%"=="4" goto :kill_all_services

REM Prompt user to enter PID
set /p PID=Enter the PID to kill: 

REM Kill the process with the specified PID
taskkill /F /PID %PID%

echo Process with PID %PID% has been killed.

REM Show updated list of processes
echo Updated process list:
for /f "tokens=2" %%b in ('tasklist /FI "IMAGENAME eq java.exe" /FI "USERNAME eq %CURRENT_USER%" /NH') do (
    REM Exclude PIDs used by Jenkins
    set "EXCLUDE_PID=false"
    for /f %%c in ('echo %%b ^| findstr /i /c:"C:\Program Files (x86)\Jenkins\jre\bin"') do (
        set "EXCLUDE_PID=true"
    )

    REM Display the PID if it is not excluded
    if "!EXCLUDE_PID!"=="false" (
        echo pid= %%b
    )
)

REM Prompt for another action
goto kill_loop

:refresh_list
REM Refresh the process list
goto kill_loop

:search_by_port
REM Prompt user for the port number
set /p PortNo=Enter the port number to search: 

REM Execute netstat command to search by port
netstat -ao | find "%PortNo%"

REM Prompt for another action
goto kill_loop

:kill_all_services
REM Prompt user for confirmation
set /p Confirmation=Are you sure you want to kill all services created by you? (y/n): 

REM Check user confirmation
if /I "%Confirmation%"=="y" (
    REM Kill all PIDs created by the current user for java.exe process
    for /f "tokens=2" %%d in ('tasklist /FI "IMAGENAME eq java.exe" /FI "USERNAME eq %CURRENT_USER%" /NH') do (
        taskkill /F /PID %%d
    )

    echo All services created by you have been killed.
) else (
    echo Operation canceled.
)

REM Prompt for another action
goto kill_loop

:eof
pause
In this updated code, I added the following changes:

Added option 4: KIll_ALL_SERVICES in the prompt for user action.

Added a new label :kill_all_services to handle the "KIll_ALL_SERVICES " option.

Prompted the user for confirmation with set /p Confirmation=.

Checked the user confirmation and executed the command taskkill /F /PID %%d to kill all PIDs created by the current user for the java.exe process.

Please note that killing all services created by the user can have








 
REM --------------------------------  MVN CMD  Action Module End  --------------------------------
