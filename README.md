# Devsu QA Automation Suite

Proyecto de automatización de pruebas para Devsu, enfocado en validar flujos críticos de **API** y **web** usando BDD.

## Descripción del proyecto

Este repositorio contiene pruebas automatizadas para:

- **Gestión de usuarios (API)** con Karate:
  - signup exitoso
  - validación de usuario existente
  - login exitoso
  - login inválido
- **Flujo de compra web** con Serenity BDD + Screenplay + Cucumber:
  - selección de productos
  - checkout
  - validación de confirmación

### Stack técnico

- Java 17
- Gradle (wrapper incluido)
- Serenity BDD
- Cucumber (JUnit Platform)
- Karate 1.4.1

---

## Instalación

### 1) Clonar repositorio

```bash
git clone https://github.com/edwardrod/testDevsu.git
cd testDevsu
```

### 2) Verificar prerrequisitos

- Java 17 instalado (`java -version`)
- Permisos para ejecutar `gradlew` / `gradlew.bat`

### 3) Instalar dependencias y compilar pruebas

Windows (PowerShell):

```powershell
.\gradlew.bat cleanTest testClasses
```

Linux/Mac:

```bash
./gradlew cleanTest testClasses
```

---

## Ejemplos de uso

### Ejecutar todas las pruebas

Windows:

```powershell
.\gradlew.bat clean test
```

Linux/Mac:

```bash
./gradlew clean test
```

### Ejecutar solo pruebas de creación de cuenta (Karate)

```powershell
.\gradlew.bat cleanTest test --tests "com.devsu.runners.TestRunnerCrearCuenta"
```

### Ejecutar solo pruebas de inicio de sesión (Karate)

```powershell
.\gradlew.bat cleanTest test --tests "com.devsu.runners.TestRunnerInicioSesion"
```

### Ejecutar solo flujo de compra web (Cucumber/Serenity)

```powershell
.\gradlew.bat cleanTest test --tests "com.devsu.runners.TestsRunnerFlujoCompra"
```

### Ejecutar con más detalle en consola

```powershell
.\gradlew.bat cleanTest test --tests "com.devsu.runners.TestRunnerCrearCuenta" --info --stacktrace
```

---

## Reportes

Después de ejecutar pruebas, puedes revisar:

- Reporte de pruebas Gradle:
  - `build/reports/tests/test/index.html`
- Reporte Karate:
  - `build/karate-reports/karate-summary.html`
- Reporte Serenity:
  - `target/site/serenity/index.html`

---

## Entrega final (.zip / .rar)

Para cumplir con la entrega solicitada (archivos + scripts + reportes + documentación):

- `readme.txt`: instrucciones paso a paso de ejecución.
- `conclusiones.txt`: hallazgos y conclusiones del ejercicio.

### Generar `.zip` automáticamente en Windows (PowerShell)

```powershell
.\scripts\generar-entrega.ps1
```

El archivo se genera en `dist/` con nombre versionado por fecha y hora.

### Limpiar reportes sin re-ejecutar pruebas

```powershell
.\gradlew.bat clean
Remove-Item -Recurse -Force .\target\site\serenity, .\karate-reports -ErrorAction SilentlyContinue
```

---

## Estructura principal

```text
src/test/resources/features/
  ├─ gestionUsuario.feature
  └─ flujoCompra.feature

src/test/java/com/devsu/runners/
  ├─ TestRunnerCrearCuenta.java
  ├─ TestRunnerInicioSesion.java
  └─ TestsRunnerFlujoCompra.java
```

---

## Pautas de contribución

¡Las contribuciones son bienvenidas!

1. Crea una rama desde `main`:
   - `feature/<nombre-cambio>`
   - `fix/<nombre-bug>`
2. Mantén los escenarios BDD legibles y orientados a negocio.
3. Usa nombres claros en escenarios, ejemplos y runners.
4. Ejecuta pruebas relevantes antes de abrir PR.
5. Incluye en tu PR:
   - objetivo del cambio
   - evidencia de ejecución (comando + resultado)
   - impactos en features/runners

### Convenciones recomendadas

- Un escenario = una intención de negocio.
- Evitar lógica condicional compleja dentro de `.feature` cuando sea posible.
- Preferir `Scenario Outline` + `Examples` para datos parametrizados.

---

## Mantenimiento

Si VS Code muestra errores de import pero Gradle compila correctamente:

1. `Java: Clean Java Language Server Workspace`
2. `Developer: Reload Window`
3. `./gradlew --refresh-dependencies`

---

## Licencia

Este proyecto se entrega como base técnica para evaluación/uso en contexto Devsu.
