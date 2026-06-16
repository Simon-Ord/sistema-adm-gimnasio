@echo off
title Sistema Gimnasio - Validar Ingreso
echo ============================================
echo   Sistema de Gestion - Gimnasio (Grupo 2)
echo   Iniciando aplicacion...
echo ============================================
echo.

set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.8.9-hotspot"
set "PATH=%JAVA_HOME%\bin;%PATH%"

cd /d "E:\Universidad\Analisis y diseño de sistemas\G2-Sistema-Gimnasio\sistema-adm-gym"

echo Usando Java:
java -version
echo.
echo Lanzando aplicacion (puede tardar unos segundos)...
echo.

mvn exec:java

echo.
echo La aplicacion se cerro. Presiona una tecla para salir.
pause >nul