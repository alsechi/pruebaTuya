🤖 Automatización SwagLabs – Prueba Técnica Tuya 2026

Proyecto de automatización de pruebas para [saucedemo.com/v1](https://www.saucedemo.com/v1/) usando el stack requerido por Tuya.

---

## 🛠️ Stack tecnológico

| Herramienta       | Versión  | Rol                              |
|-------------------|----------|----------------------------------|
| Java (JDK)        | 17       | Lenguaje base                    |
| Gradle            | 8.x      | Build tool                       |
| Serenity BDD      | 5.3.9    | Framework de reportes y pruebas  |
| Screenplay        | 5.3.9    | Patrón de diseño para actores    |
| Selenium          | Incluido | Driver de navegador              |
| Cucumber          | 5.3.9    | Definición de escenarios         |
| Gherkin           | Español  | Lenguaje de features             |

---

## ⚙️ Instalación del entorno (desde cero)

### 1. Instalar Java 17

**Windows:**
1. Descargar desde: https://adoptium.net/es/temurin/releases/?version=17
2. Seleccionar: Windows → x64 → JDK → `.msi`
3. Ejecutar el instalador y seguir los pasos
4. Verificar: abrir CMD y ejecutar:
   ```
   java -version
   ```
   Debe mostrar: `openjdk version "17.x.x"`

**Configurar JAVA_HOME (si no se configuró automáticamente):**
- Panel de Control → Sistema → Variables de entorno
- Nueva variable de sistema: `JAVA_HOME` = `C:\Program Files\Eclipse Adoptium\jdk-17.x.x`
- En `Path`, agregar: `%JAVA_HOME%\bin`

---

### 2. Instalar Gradle 8

**Opción A – Con el Wrapper (recomendado, sin instalación):**

El proyecto incluye el wrapper de Gradle. Simplemente ejecuta:
```bash
./gradlew --version    # Mac/Linux
gradlew.bat --version  # Windows
```
Gradle se descarga automáticamente.

**Opción B – Instalación manual:**
1. Descargar desde: https://gradle.org/releases/ → Gradle 8.5 → binary-only
2. Descomprimir en `C:\Gradle`
3. Agregar `C:\Gradle\gradle-8.5\bin` al `Path`
4. Verificar: `gradle --version`

---

### 3. Instalar Google Chrome

Descargar desde: https://www.google.com/chrome/
> WebDriverManager descarga el ChromeDriver automáticamente, no es necesario instalarlo manualmente.

---

## 🚀 Cómo ejecutar el proyecto

### Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/tuya-automation-swaglabs.git
cd tuya-automation-swaglabs
git checkout feature/historiaUsuario
```

### Ejecutar TODOS los tests
```bash
./gradlew test aggregate
```

### Ejecutar por tag (caso específico)
```bash
./gradlew test -Dcucumber.filter.tags="@CP-001"
./gradlew test -Dcucumber.filter.tags="@compra"
./gradlew test -Dcucumber.filter.tags="@carrito"
```

### Generar solo el reporte (sin ejecutar tests)
```bash
./gradlew aggregate
```

### Ver el reporte
Abrir en el navegador:
```
target/site/serenity/index.html
```

---

## 📁 Estructura del proyecto

```
tuya-automation-swaglabs/
├── build.gradle                          # Configuración de dependencias
├── settings.gradle                       # Nombre del proyecto
├── gradle/wrapper/
│   └── gradle-wrapper.properties         # Versión de Gradle (8.5)
│
└── src/test/
    ├── resources/
    │   ├── serenity.conf                 # Configuración de Serenity/WebDriver
    │   └── features/
    │       ├── compra/
    │       │   ├── login_y_validacion_producto.feature   # CP-001, CP-002
    │       │   └── compra_multiple_productos.feature     # CP-008 (3-5 productos)
    │       └── carrito/
    │           └── remover_articulo_carrito.feature      # CP-006
    │
    └── java/co/tuya/automation/
        ├── runners/
        │   └── SwagLabsTestRunner.java   # Runner de Cucumber + Serenity
        ├── stepdefinitions/
        │   └── SwagLabsStepDefinitions.java  # Implementación de los pasos Gherkin
        ├── tasks/                        # Tareas de Screenplay (acciones del actor)
        │   ├── IniciarSesion.java
        │   ├── AgregarProductoAlCarrito.java
        │   └── RealizarCheckout.java
        ├── questions/                    # Preguntas de Screenplay (verificaciones)
        │   ├── ElCatalogoDeProdutos.java
        │   └── ElTextoDelElemento.java
        └── pages/                        # Localizadores de elementos UI
            ├── LoginPage.java
            ├── InventoryPage.java
            ├── ProductPage.java
            └── CartPage.java
```

---

## 🎭 Patrón Screenplay

El proyecto implementa el patrón **Screenplay** con los siguientes roles:

| Componente   | Responsabilidad                                        | Ejemplo                          |
|--------------|--------------------------------------------------------|----------------------------------|
| **Actor**    | Quien realiza las acciones                             | `usuario`                        |
| **Task**     | Agrupación de acciones (qué hace el actor)             | `IniciarSesion`, `RealizarCheckout` |
| **Action**   | Interacción atómica con la UI                          | `Click`, `Enter`                 |
| **Question** | Verificación del estado de la UI                       | `ElTextoDelElemento`, `ElCatalogoDeProdutos` |
| **Page**     | Localizadores de elementos (sin lógica de negocio)     | `LoginPage`, `InventoryPage`     |

---



## 👤 Autor

Analista QA Jorge Alejandro Vargas– Prueba Técnica Tuya 2026
