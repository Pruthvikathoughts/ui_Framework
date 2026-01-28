package utils;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.nio.file.*;

import driver.DriverManager;

public class ScreenshotUtils {
	
	public static String takeScreenshot(String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            File src = ts.getScreenshotAs(OutputType.FILE);

            String path = System.getProperty("user.dir") +
                    "/reports/screenshots/" + testName + ".png";

            Files.createDirectories(Paths.get(System.getProperty("user.dir") +
                    "/reports/screenshots/"));

            Files.copy(src.toPath(), Paths.get(path), StandardCopyOption.REPLACE_EXISTING);

            return path;

        } catch (Exception e) {
            return null;
        }
    }
    

}
