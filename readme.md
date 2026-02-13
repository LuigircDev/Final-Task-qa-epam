# SauceDemo Test Automation Framework

## Descripción

Framework de automatización de pruebas end-to-end para la aplicación web SauceDemo (https://www.saucedemo.com/), una tienda de demostración utilizada para practicar testing.

El framework implementa múltiples patrones de diseño para lograr un código mantenible, escalable y siguiendo los principios SOLID.

---

## Casos de Prueba

| ID   | Caso de Prueba                 | Descripción                                                       | Resultado Esperado                              |
|------|--------------------------------|-------------------------------------------------------------------|-------------------------------------------------|
| UC-1 | Login con credenciales vacías  | Ingresar credenciales, limpiar ambos campos y hacer clic en Login | Error: "Username is required"                   |
| UC-2 | Login solo con usuario         | Ingresar solo el username y hacer clic en Login                   | Error: "Password is required"                   |
| UC-3 | Login con credenciales válidas | Ingresar usuario y contraseña válidos                             | Redirección al Dashboard con título "Swag Labs" |

### Usuarios de Prueba

| Usuario       | Contraseña   | Descripción                   |
|---------------|--------------|-------------------------------|
| standard_user | secret_sauce | Usuario estándar              |
| visual_user   | secret_sauce | Usuario para pruebas visuales |

---

## Stack Tecnológico

| Componente        | Tecnología         | Versión  |
|-------------------|--------------------|----------|
| Lenguaje          | Java               | 11       |
| Automatización    | Selenium WebDriver | 4.15.0   |
| Build Tool        | Maven              | 3.9+     |
| Testing Framework | JUnit 5            | 5.10.1   |
| Assertions        | Hamcrest           | 2.2      |
| Logging           | Log4j2             | 2.22.0   |
| Browsers          | Chrome, Edge       | Latest   |
| Locators          | XPath              | -        |

---

## Estructura del Proyecto

El proyecto sigue una estructura Maven estándar dividida en código principal y código de pruebas.

### Código Principal (src/main/java/com/saucedemo)

**Paquete adapter:** Contiene la implementación del patrón Adapter con la clase `WebDriverAdapter.java` que simplifica la interfaz de WebDriver.

**Paquete decorator:** Contiene la implementación del patrón Decorator con la clase `LoggingWebDriver.java` que añade logging a las operaciones de WebDriver.

**Paquete factory:** Contiene la implementación del patrón Abstract Factory con las clases `AbstractDriverFactory.java` (interface), `ChromeDriverFactory.java`, `EdgeDriverFactory.java` y `DriverFactoryProvider.java`.

**Paquete pages:** Contiene los Page Objects con las clases `BasePage.java`, `LoginPage.java` y `DashboardPage.java`.

### Código de Pruebas (src/test/java/com/saucedemo)

**Paquete base:** Contiene `BaseTest.java`, la clase base que configura el entorno de pruebas.

**Paquete data:** Contiene `TestDataProvider.java` con los datos de prueba parametrizados.

**Paquete tests:** Contiene `LoginTest.java` con los casos de prueba.

### Recursos

**src/main/resources:** Contiene `log4j2.xml` para configuración de logging.

**src/test/resources:** Contiene `junit-platform.properties` para configuración de JUnit.

---

## Patrones de Diseño Implementados

### Abstract Factory Pattern

Crea instancias de WebDriver para diferentes navegadores sin exponer la lógica de creación.

`DriverFactoryProvider` actúa como el proveedor que retorna la factory apropiada según el tipo de navegador solicitado. `ChromeDriverFactory` y `EdgeDriverFactory` son las implementaciones concretas que crean los drivers específicos.

**Beneficios:** Permite agregar nuevos navegadores sin modificar el código existente, solo creando una nueva factory.

### Adapter Pattern

Simplifica la interfaz de WebDriver proporcionando métodos más simples y con waits integrados.

`WebDriverAdapter` envuelve WebDriver y expone métodos como `navigateTo()`, `type()`, `click()`, `getText()` e `isDisplayed()`. Internamente maneja los waits explícitos y el logging.

**Beneficios:** Los Page Objects no necesitan conocer los detalles de WebDriver ni manejar waits, solo usan métodos simples del adapter.

### Decorator Pattern

Añade funcionalidad de logging a WebDriver sin modificar su código original.

`LoggingWebDriver` implementa la interfaz WebDriver y envuelve una instancia real, interceptando cada llamada para agregar logs antes de delegar al driver original.

**Beneficios:** Se puede activar o desactivar el logging sin afectar el resto del código.

### Page Object Model

Encapsula los elementos y acciones de cada página en clases separadas con métodos estilo BDD.

`LoginPage` expone métodos como `givenIAmOnLoginPage()`, `whenIEnterUsername()`, `whenIClickLoginButton()` y `thenGetErrorMessage()`. Cada método retorna `this` para permitir encadenamiento.

**Beneficios:** Los tests son legibles, los cambios en la UI solo afectan al Page Object correspondiente.

---

## Flujo de Ejecución

Cuando se ejecuta un test, ocurre la siguiente secuencia:

1. El test llama a `setUp(browserType)` en BaseTest
2. BaseTest usa `DriverFactoryProvider` para obtener la factory correcta (Chrome o Edge)
3. La factory crea la instancia de WebDriver correspondiente
4. BaseTest envuelve el driver con `LoggingWebDriver` (Decorator)
5. BaseTest crea un `WebDriverAdapter` con el driver decorado
6. El test crea los Page Objects pasándoles el adapter
7. El test ejecuta los pasos usando los métodos BDD del Page Object
8. Los Page Objects usan el adapter para interactuar con el navegador
9. El test realiza las assertions con Hamcrest
10. AfterEach ejecuta `tearDown()` que cierra el navegador

---

## Principios SOLID Aplicados

**Single Responsibility:** Cada clase tiene una única responsabilidad. Las factories solo crean drivers, el adapter solo simplifica la interfaz, los Page Objects solo encapsulan páginas.

**Open/Closed:** Para agregar un nuevo navegador, se crea una nueva factory sin modificar las existentes.

**Liskov Substitution:** ChromeDriverFactory y EdgeDriverFactory son completamente intercambiables a través de la interface AbstractDriverFactory.

**Interface Segregation:** Las interfaces son pequeñas y específicas. AbstractDriverFactory solo tiene un método `createDriver()`.

**Dependency Inversion:** Los tests y Page Objects dependen de abstracciones (WebDriverAdapter), no de implementaciones concretas de WebDriver.

---

## Prerrequisitos

- Java JDK 11 o superior
- Maven 3.6 o superior
- Chrome o Edge browser instalado
