@echo off
rem Run puzzle days.   aoc            -> latest day
rem                    aoc 3          -> day 3
rem                    aoc 1 2 3      -> several days
rem                    aoc all        -> every day that exists
mvn -q compile exec:java "-Dexec.args=%*"
