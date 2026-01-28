package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import Config.ConfigReader;
import driver.DriverManager;

import java.time.Duration;
import java.util.Properties;


public class WaitUtils {

	
	  private static WebDriverWait getWait() {
	        Properties prop = ConfigReader.getProperties();
	        return new WebDriverWait(
	                DriverManager.getDriver(),
	                Duration.ofSeconds(Long.parseLong(prop.getProperty("timeout")))
	        );
	    }

	    public static WebElement waitForVisibility(By locator) {
	        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public static WebElement waitForClickable(By locator) {
	        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
	    }
}
