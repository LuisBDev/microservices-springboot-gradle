@echo off


REM ======================
REM API SERVICE
REM ======================
echo Creating api service...

call spring init ^
  --boot-version=3.5.9 ^
  --type=gradle-project ^
  --java-version=21 ^
  --packaging=jar ^
  --name=api ^
  --package-name=pe.joedayz.microservices.api ^
  --groupId=pe.joedayz.microservices.api ^
  --dependencies=webflux ^
  --version=1.0.0-SNAPSHOT ^
  api


REM ======================
REM UTIL SERVICE
REM ======================
echo Creating util service...

call spring init ^
  --boot-version=3.5.9 ^
  --type=gradle-project ^
  --java-version=21 ^
  --packaging=jar ^
  --name=util ^
  --package-name=pe.joedayz.microservices.util ^
  --groupId=pe.joedayz.microservices.util ^
  --dependencies=webflux ^
  --version=1.0.0-SNAPSHOT ^
  util



echo ============================================
echo All projects created successfully
echo ============================================

echo Completado!
pause
