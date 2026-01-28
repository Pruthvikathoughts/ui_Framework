package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class singlepage_xpath {

    public WebDriver driver;

    @FindBy(xpath = "//h2[normalize-space()='Radio Button Example']")
    public WebElement radio_title;

    @FindBy(xpath = "//label//span[normalize-space()='Radio1']")
    public WebElement radio_1_button;

    @FindBy(xpath = "//button[@class='btn btn-primary' and normalize-space()='Validate Form']")
    public WebElement validate_button;

    // ✅ Checkbox elements
    @FindBy(css = "input[type='checkbox'][value='option1']")
    public WebElement checkboxOption1;

    @FindBy(css = "input[type='checkbox'][value='option2']")
    public WebElement checkboxOption2;

    @FindBy(css = "input[type='checkbox'][value='option3']")
    public WebElement checkboxOption3;


    
    // ✅ Helper method
    public WebElement getCheckbox(String option) {
        switch (option) {
            case "Option1":
                return checkboxOption1;
            case "Option2":
                return checkboxOption2;
            case "Option3":
                return checkboxOption3;
            default:
                throw new IllegalArgumentException("Invalid checkbox option: " + option);
        }
    }





public singlepage_xpath(WebDriver driver ) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	}
}
