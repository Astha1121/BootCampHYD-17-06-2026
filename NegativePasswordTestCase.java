package StepDefinition;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class NegativePasswordTestCase {
	
	WebDriver driver;
	
	@When("User Should Enter username and Wrong password in edit box")
	public void user_should_enter_username_and_wrong_password_in_edit_box() {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("incorrect");
		 
	}
	
	@Then("The Message displayed Your Password is invalid!")
	public void message_displayed_login_successfully() throws Exception{
		Thread.sleep(5000);
		String msg=driver.findElement(By.xpath("//*[@id=\"error\"]")).getText();
		Assert.assertEquals("Your password is invalid!", msg);
		System.out.println(msg);
		driver.quit();
	}

}