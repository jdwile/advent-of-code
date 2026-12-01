@echo off
rem Generate class + test + input placeholder.   newday 3     newday 1-12
if "%~1"=="" (
  echo Usage: newday ^<day^> [^<day^> ...]   e.g. newday 3   or   newday 1-12
  exit /b 1
)
mvn -q compile exec:java "-Dexec.mainClass=aoc.tools.NewDay" "-Dexec.args=%*"
