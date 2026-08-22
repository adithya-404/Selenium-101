@echo off
@REM Maven Wrapper Cmd Launcher
set MAVEN_CMD="C:\Users\darsh\.m2\wrapper\dists\apache-maven-3.9.11\d6d3cbd4012d4c1d840e93277aca316c\bin\mvn.cmd"
if exist %MAVEN_CMD% (
    %MAVEN_CMD% %*
) else (
    mvn %*
)
