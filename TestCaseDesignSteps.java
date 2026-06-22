package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestCaseDesignSteps {
	WebDriver driver;
	String URL = "https://practicetestautomation.com/practice-test-login/";
	

		@Given("User should Open Chrome Browser")
		public void user_should_open_chrome_browser() {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}

		@When("User should Enter URL in Browser")
		public void user_should_enter_url_in_browser() {
		   driver.get(URL);
		}

		@When("User should navigate the Home Page")
		public void user_should_navigate_the_home_page() {
		    String HomePage = driver.getTitle();	
		    System.out.println(HomePage);
		}

		
		@When("Enter UserName and Password in Edit Box")
		public void enter_user_name_and_password_in_edit_box() {
		    driver.findElement(By.id("username")).sendKeys("student");
		    driver.findElement(By.id("password")).sendKeys("Password123");
		}

		@When("Click on Login PushButton")
		public void click_on_login_push_button() {
		   driver.findElement(By.xpath("//button[@id='submit']")).click();
		}

		@Then("Message dispalyed Login Successfully")
		public void message_dispalyed_login_successfully() {

		    // 1. Get page source or visible text
		   // String pageText = driver.getPageSource();

		    // 2. Verify success message
		   // if (pageText.contains("Congratulations") || pageText.contains("successfully logged in")) {
		    //    System.out.println("Login message verified");
		  //  } else {
		     //   Assert.fail("Login success message not found");
		  //  }

		    // 3. Verify Logout button is displayed
		  //  WebElement logoutBtn = driver.findElement(By.xpath("//a[contains(text(),'Log out')]"));
		    
		   // Assert.assertEquals(logoutBtn.isDisplayed(), "Logout button is not visible");

		    //System.out.println("Logout button is displayed");
		}
		


}
