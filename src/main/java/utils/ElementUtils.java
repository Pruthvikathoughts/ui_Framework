package utils;
import org.openqa.selenium.*;

public class ElementUtils {
	 public static void click(By locator) {
	        WaitUtils.waitForClickable(locator).click();
	    }

	    public static void type(By locator, String value) {
	        WebElement element = WaitUtils.waitForVisibility(locator);
	        element.clear();
	        element.sendKeys(value);
	    }

	    public static String getText(By locator) {
	        return WaitUtils.waitForVisibility(locator).getText();
	    }

	    public static boolean isDisplayed(By locator) {
	        try {
	            return WaitUtils.waitForVisibility(locator).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }


}
