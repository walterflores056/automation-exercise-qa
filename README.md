# Reto Técnico QA Front 

## Descripción
Este proyecto corresponde a una automatización web desarrollada sobre el portal Automation Exercise:
https://www.automationexercise.com/

El objetivo es automatizar pruebas funcionales de regresión para los flujos de login, carrito de compras 
y un flujo end to end de compra, aplicando buenas prácticas de automatización QA con enfoque BDD.

---

## Tecnologías Utilizadas
* Selenium
* Cucumber
* Java
* Maven
* JUnit 4
* Page Object Model (POM)

---

## Arquitectura del Proyecto
El framework está construido bajo el patrón de diseño Page Object Model (POM), separando 
responsabilidades para facilitar mantenimiento, escalabilidad y reutilización.

* features: Contiene los escenarios escritos en lenguaje Gherkin.
* stepdefinitions: Contiene la conexión entre los pasos escritos en Gherkin y el código Java.
* pages: Contiene las clases que representan las páginas del portal web.
* actions: Contiene los flujos funcionales de negocio.
* questions: Contiene validaciones y consultas sobre el estado de la aplicación.
* hooks: Contiene acciones que se ejecutan antes y después de cada escenario.
* utils: Contiene utilidades generales del framework.

---

## Estructura del Proyecto

```text
automation-exercise-qa
│
├── pom.xml
├── README.md
│
└── src
    └── test
        ├── java
        │   └── com
        │       └── automationexercise
        │           ├── actions
        │           ├── hooks
        │           ├── pages
        │           ├── questions
        │           ├── runners
        │           ├── stepdefinitions
        │           └── utils
        │
        └── resources
            └── features
                ├── login.feature
                ├── products.feature
                └── endtoend.feature
```

---

## Precondiciones
Antes de ejecutar el proyecto, se debe contar con lo siguiente instalado:

Java JDK 17
Maven
Google Chrome
IntelliJ IDEA Community Edition o cualquier IDE compatible con Maven

Validar instalación desde terminal:

java -version
mvn -version

---

## Datos de prueba

El flujo de login exitoso requiere un usuario previamente registrado en Automation Exercise.

Los datos utilizados en los escenarios se encuentran parametrizados en los archivos .feature 
mediante Scenario Outline y tablas Examples.

---

## Instalación del proyecto

Para instalar y ejecutar el proyecto localmente, seguir los siguientes pasos:

### 1. Clonar el repositorio
```bash
git clone https://github.com/walterflores056/automation-exercise-qa.git
```
### 2. Ingresar a la carpeta del proyecto
```bash
cd automation-exercise-qa
```
### 3. Verificar herramientas necesarias
Antes de ejecutar las pruebas, validar que Java, Maven y Git estén instalados correctamente:
```bash
java -version
mvn -version
git --version
```
El proyecto fue desarrollado usando **Java 17**.

### 4. Descargar dependencias
Maven descargará automáticamente las dependencias definidas en el archivo `pom.xml`.
```bash
mvn clean install -DskipTests
```
### 5. Ejecutar una prueba de validación

---

## Ejecución de pruebas

* Ejecutar todos los escenarios
mvn clean test
* Ejecutar todo el feature de login
mvn clean test "-Dcucumber.filter.tags=@login"
* Ejecutar todo el feature de productos
mvn clean test "-Dcucumber.filter.tags=@products"
* Ejecutar todo el feature end to end
mvn clean test "-Dcucumber.filter.tags=@endtoend"

---

## Escenarios automatizados

login.feature
* Login exitoso con credenciales válidas.
* Login fallido con credenciales inválidas.

products.feature
* Agregar varios productos al carrito desde la página de productos.

endtoend.feature
* Iniciar sesión con usuario registrado. 
* Agregar varios productos al carrito. 
* Validar productos agregados. 
* Proceder con checkout. 
* Ingresar comentario de orden. 
* Completar información de pago. 
* Confirmar compra. 
* Validar orden realizada. 
* Cerrar sesión.

---

## Reportes

El proyecto genera reporte HTML de Cucumber en la siguiente ruta:
target/cucumber-reports/cucumber.html

Para abrirlo desde PowerShell:
start target\cucumber-reports\cucumber.html

El reporte incluye:
- Feature ejecutado.
- Escenario ejecutado.
- Resultado por step.
- Estado Passed / Failed.
- Capturas de pantalla por cada paso ejecutado.

---

## Buenas Prácticas Implementadas
- Uso de Page Object Model.
- Separación de responsabilidades por capas.
- Step Definitions limpios y legibles.
- Escenarios escritos en Gherkin.
- Uso de Scenario Outline para pruebas dinámicas.
- Reutilización de métodos comunes.
- Centralización del WebDriver.
- Uso de esperas explícitas.
- Evita el uso de Thread.sleep.
- Generación de reportes Cucumber.
- Capturas automáticas por step.
- Bloqueo de recursos publicitarios desde la configuración del navegador para mejorar estabilidad.

---

## Autor

Walter Flores Monzon
