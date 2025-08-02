package com.pazstack;

import com.pazstack.utils.ScreenshotUtil;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class CrossBrowserTest {

    private WebDriver driver;
    private ExtentReports extent;
    private ExtentTest test;

    @BeforeClass
    public void setupReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @Test
    public void testChrome() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Captura de pantalla
        ScreenshotUtil.capture(driver, "chrome_home");

        // Reporte
        test = extent.createTest("Chrome Test");
        test.pass("Página cargada correctamente");
        try {
            test.addScreenCaptureFromPath("screenshots/chrome_home.png");
        } catch (Exception e) {
            test.fail("No se pudo adjuntar la imagen");
        }

        driver.quit();
    }

    @AfterClass
    public void tearDownReport() {
        extent.flush();
    }
}