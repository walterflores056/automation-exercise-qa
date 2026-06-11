# Reto Técnico — Automation Exercise (QA)

Proyecto de automatización funcional para el sitio https://www.automationexercise.com/.
Automatiza flows clave (login, carrito y compra end-to-end) usando BDD (Cucumber) y Page Object Model.

Estado: listo para ejecución local y CI.

---

## Tecnologías utilizadas
- Lenguaje: Java 17
- Frameworks: Selenium, Cucumber, JUnit 4
- Build: Maven
- Diseño: Page Object Model (Pages / Actions / Questions / Step Definitions)
- Gherkin para definición de escenarios
- Reportes: Cucumber HTML y JSON
- Git para control de versiones
- IntelliJ IDEA Community Edition como IDE recomendado

---

## Estructura del repositorio

El proyecto utiliza una arquitectura basada en Page Object Model, organizada por responsabilidades:

```text
automation-exercise-qa/
├─ pom.xml
├─ README.md
├─ src
│  ├─ main
│  │  └─ java
│  │     └─ com/automationexercise/
│  │        └─ ... (clases de la aplicación si aplica)
│  └─ test
│     ├─ java
│     │  └─ com/automationexercise
│     │     ├─ actions
│     │     │  ├─ CheckoutActions.java
│     │     │  ├─ LoginActions.java
│     │     │  ├─ OrderActions.java
│     │     │  ├─ PaymentActions.java
│     │     │  └─ ProductActions.java
│     │     ├─ hooks
│     │     │  └─ Hooks.java
│     │     ├─ pages
│     │     │  ├─ BasePage.java
│     │     │  ├─ CartPage.java
│     │     │  ├─ CheckoutPage.java
│     │     │  ├─ HomePage.java
│     │     │  ├─ LoginPage.java
│     │     │  ├─ OrderPlacedPage.java
│     │     │  ├─ PaymentPage.java
│     │     │  └─ ProductsPage.java
│     │     ├─ questions
│     │     │  ├─ CartQuestions.java
│     │     │  ├─ LoginQuestions.java
│     │     │  └─ OrderQuestions.java
│     │     ├─ runners
│     │     │  └─ TestRunner.java
│     │     ├─ stepdefinitions
│     │     │  ├─ LoginStepDefinitions.java
│     │     │  └─ ProductStepDefinitions.java
│     │     └─ utils
│     │        ├─ Constants.java
│     │        └─ DriverManager.java
│     └─ resources
│        └─ features
│           ├─ login.feature
│           ├─ products.feature
│           └─ endtoend.feature
└─ target/ (artefactos de build)
```
* features: Contiene los escenarios escritos en lenguaje Gherkin.
* stepdefinitions: Contiene la conexión entre los pasos escritos en Gherkin y el código Java.
* pages: Contiene las clases que representan las páginas del portal web.
* actions: Contiene los flujos funcionales de negocio.
* questions: Contiene validaciones y consultas sobre el estado de la aplicación.
* hooks: Contiene acciones que se ejecutan antes y después de cada escenario.
* runners: Contiene la clase que configura y ejecuta los tests.
* utils: Contiene utilidades generales del framework como el DriverManager para manejar el WebDriver.
* target: Carpeta generada por Maven que contiene los artefactos de build, incluyendo los reportes de pruebas.

---

## Precondiciones (local)

- Java JDK 17
- Maven
- Google Chrome
- Git (para clonar el repositorio)
- IntelliJ IDEA Community Edition

Verifica desde PowerShell:

```powershell
java -version
mvn -version
git --version
```

---

## Instalación y dependencias

1. Clona el repositorio:

```bash
git clone https://github.com/walterflores056/automation-exercise-qa.git
cd automation-exercise-qa
```

2. Descarga dependencias:

```bash
mvn clean install -DskipTests
```

---

## Ejecutar pruebas

Ejecutar todos los escenarios:

```bash
mvn clean test
```

Ejecutar un feature por tag (ejemplo `@login`):

```bash
mvn clean test "-Dcucumber.filter.tags=@login"
```

Ejecutar un feature por tag (ejemplo `@products`):

```bash
mvn clean test "-Dcucumber.filter.tags=@products"
```

Ejecutar un feature por tag (ejemplo `@endtoend`):

```bash
mvn clean test "-Dcucumber.filter.tags=@endtoend"
```

---

## Escenarios automatizados

* `@login`:
    - Login exitoso con credenciales válidas.
    - Login fallido con credenciales inválidas.
* `@products`:
    - Agregar varios productos al carrito desde la página de productos.
    - Validar que los productos agregados se visualizan correctamente en el carrito.
* `@endtoend`:
    - Iniciar sesión con usuario registrado.
    - Ingresar a la página de productos.
    - Agregar varios productos al carrito.
    - Validar productos en el carrito.
    - Proceder con checkout.
    - Agregar comentario de orden.
    - Completar datos de tarjeta.
    - Confirmar pago.
    - Validar mensaje de orden realizada.
    - Continuar después de la orden.
    - Cerrar sesión.
    - Validar retorno a opción de login.

---

## Reportes y artefactos

- Reporte HTML generado por Cucumber: `target/cucumber-reports/cucumber.html`
- Reporte JSON: `target/cucumber-reports/cucumber.json`
        
Abrir desde PowerShell:

```powershell
start target\cucumber-reports\cucumber.html
```

El reporte incluye:
- Feature ejecutado.
- Escenario ejecutado.
- Resultado por step.
- Estado Passed / Failed.
- Capturas de pantalla por cada paso ejecutado.

---

## Buenas prácticas y decisiones de diseño

- Separación clara: Pages (selectores), Actions (flujos), Questions (consultas/asserts).
- Uso de esperas explícitas en `BasePage` para evitar `Thread.sleep`.
- Bloqueo de solicitudes publicitarias en `DriverManager` para mejorar estabilidad.
- Capturas automáticas tras cada step (ajustable).
- Recomendación futura: migrar `DriverManager` a `ThreadLocal<WebDriver>` para permitir paralelismo.
- Uso de `Scenario Outline` y tablas `Examples` para mantener datos de prueba organizados.
- Step Definitions limpios y legibles.
- 

---

## Datos de prueba

Los escenarios usan `Scenario Outline` y tablas `Examples` dentro de los `.feature`.
Esto permite mantener los datos de prueba organizados y fácilmente modificables sin tocar el código Java.

---

## Autor

Walter Flores Monzon
