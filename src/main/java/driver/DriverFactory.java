package driver;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static void initDriver() {

        Properties prop = ConfigReader.getProperties();
        String browser = prop.getProperty("browser");
        String headless = prop.getProperty("headless");
        int timeout = Integer.parseInt(prop.getProperty("timeout"));

        WebDriver driver;

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            if (headless.equalsIgnoreCase("true")) {
                options.addArguments("--headless=new");
            }

            // ✅ Selenium 4 uses British spelling:
            // This auto-accepts any "unexpected" alerts so your test doesn't crash
            options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.ACCEPT);

            driver = new ChromeDriver(options);

        } else {
            throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));

        DriverManager.setDriver(driver);
    }

    public static void quitDriver() {
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            driver.quit();
            DriverManager.unload();
        }
    }
}
