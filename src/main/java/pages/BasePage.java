package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driver.DriverManager;
import utils.ElementUtils;
import utils.WaitUtils;

public class BasePage {
	

    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverManager.getDriver();
    }

    protected void click(By locator) {
        ElementUtils.click(locator);
    }

    protected void type(By locator, String value) {
        ElementUtils.type(locator, value);
    }

    protected String getText(By locator) {
        return ElementUtils.getText(locator);
    }

    protected boolean isDisplayed(By locator) {
        return ElementUtils.isDisplayed(locator);
    }

}
