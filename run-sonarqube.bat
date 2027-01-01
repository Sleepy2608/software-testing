@echo off
setlocal EnableExtensions

set "COMPOSE_FILE=docker-compose.sonarqube.yml"
set "ACTION=%~1"
if "%ACTION%"=="" set "ACTION=start"

where docker >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Docker chua duoc cai dat hoac chua co trong PATH.
    exit /b 1
)

if /I "%ACTION%"=="start" goto start_sonar
if /I "%ACTION%"=="stop" goto stop_sonar
if /I "%ACTION%"=="scan" goto scan_sonar

echo Cach dung:
echo   run-sonarqube.bat start   - Khoi dong SonarQube local tai http://localhost:9000
echo   run-sonarqube.bat stop    - Dung SonarQube local
echo   run-sonarqube.bat scan    - Quet ma nguon (can bien moi truong SONAR_TOKEN)
exit /b 1

:start_sonar
echo [INFO] Dang khoi dong SonarQube Community Build va PostgreSQL...
docker compose -f "%COMPOSE_FILE%" up -d
if errorlevel 1 exit /b 1
echo [INFO] Da khoi dong container. Cho 30-60 giay roi truy cap: http://localhost:9000
echo [INFO] Tai khoan mac dinh lan dau: admin / admin (he thong se yeu cau doi mat khau).
exit /b 0

:stop_sonar
echo [INFO] Dang dung SonarQube...
docker compose -f "%COMPOSE_FILE%" down
exit /b 0

:scan_sonar
if "%SONAR_TOKEN%"=="" (
    echo [ERROR] Chua co bien moi truong SONAR_TOKEN.
    echo Vi du:
    echo   set SONAR_TOKEN=squ_xxxxxxxxx
    echo   run-sonarqube.bat scan
    exit /b 1
)

if not exist "Code\Server\target\classes" (
    echo [WARN] Chua thay Code\Server\target\classes. Hay chay backend test truoc de co bytecode Java va JaCoCo coverage:
    echo        cd Code\Server ^&^& .\mvnw.cmd test -B --no-transfer-progress
)

echo [INFO] Dang chay SonarScanner CLI qua Docker...
docker run --rm ^
    -e SONAR_HOST_URL="http://host.docker.internal:9000" ^
    -e SONAR_TOKEN="%SONAR_TOKEN%" ^
    -v "%cd%:/usr/src" ^
    sonarsource/sonar-scanner-cli:latest
exit /b %errorlevel%
