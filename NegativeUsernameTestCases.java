package StepDefinition;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class NegativeUsernameTestCases {
	WebDriver driver;
	
	@When("User Should Enter Wrong username and password in edit box")
	public void enter_username_and_password_in_edit_box() {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Incorrectstudent");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
		 
	}
	
	@Then("The Message displayed Your username is invalid!")
	public void message_displayed_login_successfully() throws Exception{
		
		Thread.sleep(5000);
		String errormsg = driver.findElement(By.xpath("//*[@id=\"error\"]")).getText();
		Assert.assertEquals("Your username is invalid!", errormsg);
		System.out.println(errormsg);
		driver.quit();
	}

}