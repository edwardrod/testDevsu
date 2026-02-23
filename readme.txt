Devsu QA Automation Suite - Instrucciones de ejecución (paso a paso)

1) Prerrequisitos
- Java 17 instalado y disponible en PATH.
- Gradle Wrapper disponible en el repositorio (gradlew / gradlew.bat).
- Acceso a internet para descargar dependencias la primera vez.

2) Clonar y abrir el proyecto
- git clone https://github.com/edwardrod/testDevsu.git
- cd testDevsu

3) Compilar clases de pruebas
Windows (PowerShell):
- .\gradlew.bat cleanTest testClasses

Linux/Mac:
- ./gradlew cleanTest testClasses

4) Ejecutar pruebas
4.1) Todas las pruebas
- Windows: .\gradlew.bat clean test
- Linux/Mac: ./gradlew clean test

4.2) Solo creación de cuenta (Karate)
- .\gradlew.bat cleanTest test --tests "com.devsu.runners.TestRunnerCrearCuenta"

4.3) Solo inicio de sesión (Karate)
- .\gradlew.bat cleanTest test --tests "com.devsu.runners.TestRunnerInicioSesion"

4.4) Solo flujo de compra web (Cucumber/Serenity)
- .\gradlew.bat cleanTest test --tests "com.devsu.runners.TestsRunnerFlujoCompra"

5) Revisar reportes generados
- Gradle: build/reports/tests/test/index.html
- Karate: build/karate-reports/karate-summary.html
- Serenity: target/site/serenity/index.html

6) Limpiar reportes sin ejecutar pruebas
- .\gradlew.bat clean
- (Opcional para limpiar reportes adicionales)
  Remove-Item -Recurse -Force .\target\site\serenity, .\karate-reports -ErrorAction SilentlyContinue

7) Generar archivo de entrega (.zip)
- Ejecutar: .\scripts\generar-entrega.ps1
- Resultado esperado: carpeta dist/ con un archivo .zip versionado por fecha y hora.

8) Contenido mínimo de la entrega
- Código fuente del proyecto.
- Scripts de ejecución/empaquetado.
- Reportes de evidencia.
- Este archivo readme.txt.
- Archivo conclusiones.txt.

Notas
- Si hay errores de import en VS Code pero Gradle compila:
  1. Java: Clean Java Language Server Workspace
  2. Developer: Reload Window
  3. ./gradlew --refresh-dependencies
