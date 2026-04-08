```md id="f3k9m1"
# Automatización Web - Plataforma Healthcare

Proyecto de automatización web desarrollado con **Java + Selenium + Cucumber + Maven + Lippia Framework**, orientado a la validación de flujos funcionales en una plataforma de salud digital.

---

## 📋 Descripción

Este proyecto automatiza escenarios funcionales críticos de una aplicación web del ámbito healthcare, validando comportamiento de interfaz, reglas de negocio y mensajes del sistema.

Los casos de prueba fueron diseñados siguiendo el patrón **BDD (Behavior Driven Development)**, utilizando archivos `.feature` en Gherkin y una estructura modular basada en:

- **Features**
- **Steps**
- **Services**
- **Constants**

---

## 🧰 Tecnologías utilizadas

- **Java**
- **Selenium WebDriver**
- **Cucumber**
- **Maven**
- **TestNG**
- **Lippia Framework**
- **WebDriverManager**

---

## 📁 Estructura del proyecto

```bash
src
├── main
│   └── resources
│       ├── browsers
│       ├── config.properties
│       └── cucumber.properties
│
├── test
│   ├── java
│   │   └── com.rosanacontreras.automation
│   │       ├── constants
│   │       ├── services
│   │       └── steps
│   │
│   └── resources
│       └── web
│           └── features

✅ Escenarios automatizados

Actualmente el proyecto incluye automatización de flujos como:

Inicio de sesión exitoso
Inicio de sesión fallido
Validación de campos obligatorios
Validación de mensajes de error
Navegación funcional en módulos de la aplicación
Flujos funcionales orientados a usuario médico / paciente

Los escenarios fueron implementados con foco en mantenibilidad, reutilización de componentes y legibilidad del código.

🧪 Ejemplo de escenario BDD
Feature: Inicio de sesión de usuario médico

  Scenario: Inicio de sesión exitoso con credenciales válidas
    Given el usuario se encuentra en la página de inicio de sesión médica
    And el usuario ingresa con credenciales de usuario user y contraseña pass
    When el usuario presiona el botón Iniciar sesión
    Then el usuario verifica que se encuentra en la homepage del médico
⚙️ Ejecución del proyecto
Ejecutar pruebas en Chrome
mvn clean test -Pchrome,local,secuencial
Ejecutar pruebas en Firefox
mvn clean test -Pfirefox,local,secuencial
Ejecutar pruebas en modo headless
mvn clean test -PchromeHeadless,local,secuencial
🛠️ Buenas prácticas aplicadas
Separación de responsabilidades por capas
Centralización de selectores en clases constants
Reutilización de lógica en clases services
Escenarios legibles mediante Cucumber + Gherkin
Configuración desacoplada mediante archivos .properties
Soporte para ejecución local y grid
📌 Objetivo del proyecto

Este repositorio fue preparado como muestra técnica de automatización QA, con foco en:

diseño de framework de pruebas
automatización funcional web
mantenibilidad del código
organización de escenarios BDD
👩‍💻 Autora

Rosa Contreras
QA Tester | Automatización Web | Selenium | Java | Cucumber



