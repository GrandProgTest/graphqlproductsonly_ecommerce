@echo off
echo ================================================
echo   GraphQL Products API - Iniciando Aplicacion
echo ================================================
echo.

echo [1/3] Compilando proyecto...
call mvn clean package -DskipTests

if %errorlevel% neq 0 (
    echo.
    echo ERROR: No se pudo compilar el proyecto
    echo Revisa los errores anteriores
    pause
    exit /b 1
)

echo.
echo [2/3] Compilacion exitosa!
echo.
echo [3/3] Iniciando aplicacion...
echo.
echo ================================================
echo   ENDPOINTS DISPONIBLES:
echo ================================================
echo   GraphQL API:    http://localhost:8080/graphql
echo   GraphiQL UI:    http://localhost:8080/graphiql
echo   Swagger UI:     http://localhost:8080/swagger-ui.html
echo   REST Products:  http://localhost:8080/api/v1/products
echo   REST Categories: http://localhost:8080/api/v1/categories
echo ================================================
echo.
echo La aplicacion se esta iniciando...
echo Abre tu navegador en http://localhost:8080/graphiql para probar GraphQL
echo.

call mvn spring-boot:run
