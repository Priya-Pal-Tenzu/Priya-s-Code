@echo off
cd /d "%~dp0"
call gradlew.bat checkstyleTest
if errorlevel 1 (
    echo Failed to generate the Checkstyle report.
    exit /b 1
)
if not exist "build\reports\checkstyle\test.xml" (
    echo Checkstyle report was not created: build\reports\checkstyle\test.xml
    exit /b 1
)
python3 assesment\assess.py build\reports\checkstyle\test.xml build\chromedriver.log build\reports\tests\test\testng-results.xml assesment\INSTRUCTIONS.json