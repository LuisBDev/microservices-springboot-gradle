@echo off

if exist microservices\review-service rmdir /s /q microservices\review-service
if exist microservices\recommendation-service rmdir /s /q microservices\recommendation-service
if exist microservices\product-service rmdir /s /q microservices\product-service
if exist microservices\product-composite-service rmdir /s /q microservices\product-composite-service

if not exist microservices mkdir microservices

echo Creando microservicios...

call spring init ^
 --boot-version=3.5.9 ^
 --type=gradle-project ^
 --java-version=21 ^
 --packaging=jar ^
 --name=review-service ^
 --package-name=pe.joedayz.microservices.core.review ^
 --groupId=pe.joedayz.microservices.core.review ^
 --dependencies=actuator,webflux ^
 --version=1.0.0-SNAPSHOT ^
 microservices/review-service

call spring init ^
 --boot-version=3.5.9 ^
 --type=gradle-project ^
 --java-version=21 ^
 --packaging=jar ^
 --name=recommendation-service ^
 --package-name=pe.joedayz.microservices.core.recommendation ^
 --groupId=pe.joedayz.microservices.core.recommendation ^
 --dependencies=actuator,webflux ^
 --version=1.0.0-SNAPSHOT ^
 microservices/recommendation-service

call spring init ^
 --boot-version=3.5.9 ^
 --type=gradle-project ^
 --java-version=21 ^
 --packaging=jar ^
 --name=product-service ^
 --package-name=pe.joedayz.microservices.core.product ^
 --groupId=pe.joedayz.microservices.core.product ^
 --dependencies=actuator,webflux ^
 --version=1.0.0-SNAPSHOT ^
 microservices/product-service

call spring init ^
 --boot-version=3.5.9 ^
 --type=gradle-project ^
 --java-version=21 ^
 --packaging=jar ^
 --name=product-composite-service ^
 --package-name=pe.joedayz.microservices.composite.product ^
 --groupId=pe.joedayz.microservices.composite.product ^
 --dependencies=actuator,webflux ^
 --version=1.0.0-SNAPSHOT ^
 microservices/product-composite-service

echo Completado!
pause
