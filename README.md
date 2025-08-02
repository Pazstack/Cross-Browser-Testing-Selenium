\# 🧪 Cross-Browser Testing con Selenium y TestNG



Este proyecto automatiza pruebas en Chrome y Firefox en modo headless para validar la compatibilidad de una aplicación web.


## 📦 Tecnologías utilizadas

- Selenium WebDriver `v4.20.0`
- TestNG `v7.9.0`
- WebDriverManager `v5.7.0`
- ExtentReports `v4.1.7`
- Maven
- Visual Studio Code

---

## 📁 Estructura del proyecto

Cross-Browser-Testing-Selenium/ ├── screenshots/               # Evidencia visual (capturas PNG) ├── test-output/               # Reporte HTML generado por ExtentReports ├── src/ │   └── test/ │       └── java/ │           └── com/ │               └── pazstack/ │                   ├── CrossBrowserTest.java │                   └── utils/ │                       └── ScreenshotUtil.java ├── pom.xml                    # Configuración de dependencias ├── testng.xml                 # Suite de ejecución


📌 Notas
- Las pruebas se ejecutan en modo headless para mayor eficiencia
- El reporte incluye pasos, resultados y capturas adjuntas

---

## 🚀 Ejecución de pruebas

Desde la raíz del proyecto, ejecutá:

```bash
mvn test -DsuiteXmlFile=testng.xml

