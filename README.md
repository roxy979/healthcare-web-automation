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

