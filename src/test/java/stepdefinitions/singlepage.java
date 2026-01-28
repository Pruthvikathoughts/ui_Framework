package stepdefinitions;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Config.ConfigReader;
import driver.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.singlepage_xpath;

public class singlepage {
	
	
	
	WebDriver driver;
	singlepage_xpath xapth_page;
	 public DriverManager driverManager;
	 WebDriverWait webdriverwait;
	 String parentWindow; 
	 String childWindow;
	 String originalWindow;
	 Alert alert;
	

	
	
	
	 public singlepage() {
		    this.driver = DriverManager.getDriver();
		    this.webdriverwait = new WebDriverWait(driver, Duration.ofSeconds(8));
		    this.xapth_page = new singlepage_xpath(this.driver);
		}


	
	  @Given("User launches the practice page")
	    public void user_launches_the_practice_page() {
	        driver = DriverManager.getDriver();   
	        driver.get(ConfigReader.getProperty("baseUrl"));
	    }

	  @Then("user should get the pagetitle {string}")
	  public void user_should_get_the_pagetitle(String expectedTitle) {
	        String actualTitle = driver.getTitle();
	        Assert.assertEquals(actualTitle, expectedTitle, "Page title mismatch!");
	    
	 }

	  @Then("check the title {string}")
	    public void check_the_title(String expectedTitle) {
		  String actualText = xapth_page.radio_title.getText();
		  Assert.assertEquals(actualText, expectedTitle);

		  
	  } 

	    @When("User selects {string}")
	    public void user_selects_radio_button(String radioValue) {
	    WebElement button= xapth_page.radio_1_button;
	    button.click();		
	    }
	    
	    @When("User clicks Validate Form")
	    public void user_clicks_validate_form() {
	    WebElement button=	xapth_page.validate_button;
	    button.click();	
	    }
	  
	    @Then("user should see validation alert message")
	    public void user_should_see_validation_alert_message() {
	        Alert alert = driver.switchTo().alert();
	        String alertText = alert.getText();

	        Assert.assertEquals(
	            "Please select an option from dropdown",
	            alertText
	        );
	    }

	    @And("user accepts the alert")
	    public void user_accepts_the_alert() {
	        driver.switchTo().alert().accept();
	    }
	    	
	    	
	    	
	    @Then("Error message should be displayed")
	    public void error_message_should_be_displayed() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

	        String actualMessage = alert.getText();

	        Assert.assertEquals(
	            "Please select a radio button",
	            actualMessage
	        );

	        alert.accept();
	    }

 
	  
	    @When("User types {string} in suggestion box")
	    public void user_types_in_suggestion_box(String text) {

	        WebElement box = driver.findElement(By.id("autocomplete"));
	        box.clear();
	        box.sendKeys(text);
	    }

	    @Then("Entered text should be displayed in suggestion box")
	    public void entered_text_should_be_displayed_in_suggestion_box() {

	        WebElement box = driver.findElement(By.id("autocomplete"));
	        String actualValue = box.getAttribute("value");

	        Assert.assertFalse(actualValue.isEmpty());
	    }


	    @Then("Dropdown should display {string} as default value")
	    public void dropdown_should_display_default_value(String expectedValue) {

	        Select select = new Select(
	            driver.findElement(By.id("dropdown"))
	        );

	        Assert.assertEquals(
	            expectedValue,
	            select.getFirstSelectedOption().getText()
	        );
	    }

	  
	    @When("User opens the dropdown")
	    public void user_opens_the_dropdown() {
	        driver.findElement(By.id("dropdown")).click();
	    }

	    @Then("Dropdown should contain options:")
	    public void dropdown_should_contain_options(DataTable dataTable) {

	        Select select = new Select(
	            driver.findElement(By.id("dropdown"))
	        );

	        List<String> actualOptions = select.getOptions()
	                .stream()
	                .map(WebElement::getText)
	                .toList();

	        for (String expected : dataTable.asList()) {
	            Assert.assertTrue(
	                actualOptions.contains(expected)
	            );
	        }
	    }
	    
	
	    @When("User selects {string} from dropdown")
	    public void user_selects_from_dropdown(String option) {

	        Select select = new Select(
	            driver.findElement(By.id("dropdown"))
	        );
	        select.selectByVisibleText(option);
	    }
   
	    
	    @Then("Alert message should be displayed")
	    public void alert_message_should_be_displayed() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

	        Assert.assertTrue(
	            alert.getText().contains("You selected")
	        );
	    }
    
	    
	    @Then("Selected value should be {string}")
	    public void selected_value_should_be(String expectedValue) {

	        Select select = new Select(
	            driver.findElement(By.id("dropdown"))
	        );

	        Assert.assertEquals(
	            expectedValue,
	            select.getFirstSelectedOption().getText()
	        );
	    }

	    @When("User resets dropdown to default")
	    public void user_resets_dropdown_to_default() {

	        Select select = new Select(
	            driver.findElement(By.id("dropdown"))
	        );
	        select.selectByVisibleText("Select");
	    }
   
	    
	    
  
	    //checkbox
	    
	    @Then("Checkbox {string} should be visible")
	    public void checkbox_should_be_visible(String option) {
	        Assert.assertTrue(xapth_page.getCheckbox(option).isDisplayed());
	    }

	    @Then("All checkboxes should be unchecked by default")
	    public void all_checkboxes_should_be_unchecked_by_default() {
	        Assert.assertFalse(xapth_page.getCheckbox("Option1").isSelected());
	        Assert.assertFalse(xapth_page.getCheckbox("Option2").isSelected());
	        Assert.assertFalse(xapth_page.getCheckbox("Option3").isSelected());
	    }

	    @When("User selects checkbox {string}")
	    public void user_selects_checkbox(String option) {
	        WebElement checkbox = xapth_page.getCheckbox(option);
	        if (!checkbox.isSelected()) {
	            checkbox.click();
	        }
	    }

	    @When("User unselects checkbox {string}")
	    public void user_unselects_checkbox(String option) {
	        WebElement checkbox = xapth_page.getCheckbox(option);
	        if (checkbox.isSelected()) {
	            checkbox.click();
	        }
	    }

	    @When("User toggles checkbox {string}")
	    public void user_toggles_checkbox(String option) {
	        xapth_page.getCheckbox(option).click();
	    }

	    @Then("Checkbox {string} should be checked")
	    public void checkbox_should_be_checked(String option) {
	        Assert.assertTrue(xapth_page.getCheckbox(option).isSelected());
	    }

	    @Then("Checkbox {string} should be unchecked")
	    public void checkbox_should_be_unchecked(String option) {
	        Assert.assertFalse(xapth_page.getCheckbox(option).isSelected());
	    }

	    @When("User selects all checkboxes")
	    public void user_selects_all_checkboxes() {
	        xapth_page.getCheckbox("Option1").click();
	        xapth_page.getCheckbox("Option2").click();
	        xapth_page.getCheckbox("Option3").click();
	    }

	    @Then("All checkboxes should be checked")
	    public void all_checkboxes_should_be_checked() {
	        Assert.assertTrue(xapth_page.getCheckbox("Option1").isSelected());
	        Assert.assertTrue(xapth_page.getCheckbox("Option2").isSelected());
	        Assert.assertTrue(xapth_page.getCheckbox("Option3").isSelected());
	    }

	    @When("User refreshes the page")
	    public void user_refreshes_the_page() {
	        driver.navigate().refresh();
	    }
	    
	
	    
	    //window

	    @When("User clicks on {string}")
	    public void user_clicks_on(String buttonName) {

	        parentWindow = driver.getWindowHandle();

	        if (buttonName.equalsIgnoreCase("Open Window")) {
	            driver.findElement(By.id("openWindow")).click();
	        }
	    }

	    // ---------------- STEP 2 ----------------

	    @Then("A new window should open")
	    public void a_new_window_should_open() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(driver -> driver.getWindowHandles().size() > 1);

	        Assert.assertTrue(driver.getWindowHandles().size() > 1);
	    }

	    // ---------------- STEP 3 ----------------

	    @And("User switches to the new window")
	    public void user_switches_to_the_new_window() {

	        Set<String> windows = driver.getWindowHandles();

	        for (String win : windows) {
	            if (!win.equals(parentWindow)) {
	                childWindow = win;
	                driver.switchTo().window(childWindow);
	                break;
	            }
	        }

	        System.out.println("Switched to child window");
	    }


	    // ---------------- STEP 4 (CRITICAL FIX) ----------------

	    @And("User closes the new window")
	    public void user_closes_the_new_window() {
	        driver.close();
	        System.out.println("Child window closed");
	    }


	    // ---------------- STEP 5 ----------------

	    @And("User switches back to original window")
	    public void user_switches_back_to_original_window() {

	        webdriverwait.until(ExpectedConditions.numberOfWindowsToBe(1));
	        driver.switchTo().window(parentWindow);

	        Assert.assertEquals(driver.getTitle(), "Practice Page - Rakesh");
	    }


//multiple window
	    
	    // ---------------- SCENARIO 1 ----------------

	    @When("User clicks on {string} {int} times")
	    public void user_clicks_on_multiple_times(String buttonName, int count) {

	        parentWindow = driver.getWindowHandle();

	        for (int i = 0; i < count; i++) {
	            if (buttonName.equalsIgnoreCase("Open Window")) {
	                driver.findElement(By.id("openWindow")).click();
	            }
	        }
	    }

	    @Then("Total window count should be {int}")
	    public void total_window_count_should_be(int expectedCount) {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(driver -> driver.getWindowHandles().size() == expectedCount);

	        Assert.assertEquals(driver.getWindowHandles().size(), expectedCount);
	    }

	    // ---------------- SCENARIO 2 ----------------

	    @When("User opens {int} new windows")
	    public void user_opens_new_windows(int count) {

	        parentWindow = driver.getWindowHandle();

	        for (int i = 0; i < count; i++) {
	            driver.findElement(By.id("openWindow")).click();
	        }

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(driver -> driver.getWindowHandles().size() == count + 1);
	    }

	    @Then("User should be able to switch between all windows")
	    public void user_should_be_able_to_switch_between_all_windows() {

	        Set<String> allWindows = driver.getWindowHandles();

	        for (String window : allWindows) {
	            driver.switchTo().window(window);
	            System.out.println("Switched to window: " + window);
	        }

	        Assert.assertTrue(allWindows.size() > 1);
	    }

	    @And("User should close all new windows")
	    public void user_should_close_all_new_windows() {

	        Set<String> allWindows = driver.getWindowHandles();

	        for (String window : allWindows) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                driver.close();
	            }
	        }

	        driver.switchTo().window(parentWindow);
	        Assert.assertEquals(driver.getWindowHandles().size(), 1);
	    }

	    
	    //tab
	   

//	    @When("User clicks on {string} button")
//	    public void user_clicks_on_button(String buttonName) {
//
//	        parentWindow = driver.getWindowHandle(); // IMPORTANT
//
//	        if (buttonName.equalsIgnoreCase("Open Tab")) {
//	            driver.findElement(By.id("openTab")).click();
//	        }
//	    }


	    @Then("A new tab should open")
	    public void a_new_tab_should_open() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(driver -> driver.getWindowHandles().size() > 1);

	        Assert.assertEquals(driver.getWindowHandles().size(), 2);
	    }

	    

	    @Then("User switches to the new tab")
	    public void user_switches_to_the_new_tab() {

	        for (String window : driver.getWindowHandles()) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                break;
	            }
	        }

	        System.out.println("Switched to tab with title: " + driver.getTitle());
	    }

	    
	    

	    @Then("The new tab title should contain {string}")
	    public void the_new_tab_title_should_contain(String expectedTitle) {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(driver -> driver.getTitle().length() > 0);

	        String actualTitle = driver.getTitle();
	        Assert.assertTrue(
	            actualTitle.contains(expectedTitle),
	            "Actual title is: " + actualTitle
	        );
	    }



	    @Then("User closes the new tab")
	    public void user_closes_the_new_tab() {
	        driver.close();
	    }


	    @Then("User switches back to the original tab")
	    public void user_switches_back_to_the_original_tab() {
	        driver.switchTo().window(parentWindow);
	        Assert.assertEquals(driver.getTitle(), "Practice Page - Rakesh");
	    }
 
	    
	   
	//Alert
	    
	    
	    @When("User clicks on the Alert button")
	    public void user_clicks_on_the_alert_button() {
	        driver.findElement(By.id("alertBtn")).click();
	    }

	    @Then("Alert dialog should be displayed")
	    public void alert_dialog_should_be_displayed() {
	        alert = driver.switchTo().alert();
	        String alertText = alert.getText();
	        Assert.assertTrue(alertText.length() > 0);
	    }

	    @And("User clicks OK on the alert")
	    public void user_clicks_ok_on_the_alert() {
	        alert.accept();
	    }

	    @Then("Alert dialog should be closed")
	    public void alert_dialog_should_be_closed() {
	        try {
	            driver.switchTo().alert();
	            Assert.fail("Alert is still present");
	        } catch (Exception e) {
	            // Alert is not present – expected behavior
	            Assert.assertTrue(true);
	        } finally {
	            driver.quit();
	        }
	    }
	    
	 //confirm
	    
	    @When("User clicks on the Confirm button")
	    public void user_clicks_on_the_confirm_button() {
	        driver.findElement(By.id("confirmBtn")).click();
	    }

	    
	    @Then("Confirm alert should be displayed")
	    public void confirm_alert_should_be_displayed() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        alert = wait.until(ExpectedConditions.alertIsPresent());
	    }

	    
	    @And("User accepts the confirm alert")
	    public void user_accepts_the_confirm_alert() {
	        alert.accept();
	    }

	    
	    @Then("Result alert should be displayed with message {string}")
	    public void result_alert_should_be_displayed_with_message(String expectedMessage) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        alert = wait.until(ExpectedConditions.alertIsPresent());
	        Assert.assertEquals(alert.getText(), expectedMessage);
	    }

	    
	    @And("User accepts the result alert")
	    public void user_accepts_the_result_alert() {
	        alert.accept();
	    }

	    
	  //dismissed
	    
	    @And("User dismisses the confirm alert")
	    public void user_dismisses_the_confirm_alert() {
	        alert.dismiss();
	    }

	    
	    
	    //prompt
	    
	    @When("User clicks on the Prompt button")
	    public void user_clicks_on_the_prompt_button() {
	        driver.findElement(By.id("promptBtn")).click();
	    }
	    @Then("Prompt alert should be displayed")
	    public void prompt_alert_should_be_displayed() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        alert = wait.until(ExpectedConditions.alertIsPresent());
	    }
	    @And("User enters name {string} in the prompt")
	    public void user_enters_name_in_the_prompt(String name) {
	        alert.sendKeys(name);
	    }
	    @And("User accepts the prompt alert")
	    public void user_accepts_the_prompt_alert() {
	        alert.accept();
	    }
	    @Then("Result alert should display greeting with name {string}")
	    public void result_alert_should_display_greeting_with_name(String name) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        alert = wait.until(ExpectedConditions.alertIsPresent());
	        Assert.assertTrue(alert.getText().contains(name));
	    }
	  
	    
	    
	    
	    
	    
	    @And("User accepts the prompt alert without entering name")
	    public void user_accepts_prompt_alert_without_entering_name() {
	        alert.accept();
	    }
	    @Then("Result alert should display greeting message")
	    public void result_alert_should_display_greeting_message() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        alert = wait.until(ExpectedConditions.alertIsPresent());
	        Assert.assertTrue(alert.getText().toLowerCase().contains("hello"));
	    }
	   
	    
	  
	    @And("User dismisses the prompt alert")
	    public void user_dismisses_the_prompt_alert() {
	        alert.dismiss();
	    }
	   
	    
	    
	   
	    @And("User dismisses the prompt alert without entering name")
	    public void user_dismisses_prompt_alert_without_entering_name() {
	        alert.dismiss();
	    }
	   
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
}

