@echo off
REM --------------------------------  Paramater Section Start -------------------------------- 
SET WAITTIMEOUT=%1
ECHO TIMESTAMP=%date%-%time%
ECHO ============================================== SLEEPTIME %WAITTIMEOUT% SEC(S) ==================================
ECHO Waiting... for %WAITTIMEOUT% sec(s)
ping 127.0.0.1 -n %WAITTIMEOUT% > nul
ECHO ============================================== SLEEPTIME %WAITTIMEOUT% SEC(S) ==================================
REM --------------------------------  Paramater Section End-----------------------------------

