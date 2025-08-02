package com.pazstack.utils;

import org.openqa.selenium.*;
import java.io.*;
import java.nio.file.*;

public class ScreenshotUtil {
    public static void capture(WebDriver driver, String fileName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            File dest = new File("screenshots/" + fileName + ".png");
            dest.getParentFile().mkdirs(); // crea carpeta si no existe
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}