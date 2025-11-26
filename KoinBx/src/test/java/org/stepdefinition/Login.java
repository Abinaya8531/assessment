package org.stepdefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.pom.LoginPojo;
import org.pom.RegistrationPojo;
import org.utilities.ReusableClass;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Login extends ReusableClass {

	public static LoginPojo l;
	public static Robot ro;
	
	String excelPath = System.getProperty("user.dir") + "/TestData/data.xlsx";
	String screenshotPath = System.getProperty("user.dir") + "/target/login.png";

	@Given("User is on login page")
	public void user_is_on_login_page() {

		// launchBrowser("https://koinbx.com/");
	}

	@When("Click login button")
	public void click_login_button() throws InterruptedException, AWTException {

		time(5000);

		ro = new Robot();

		ro.keyPress(KeyEvent.VK_ESCAPE);
		ro.keyRelease(KeyEvent.VK_ESCAPE);

		l = new LoginPojo();
		WebElement login = l.getLogin();
		buttonClick(login);
	}

	@When("User enter login email")
	public void user_enter_login_email() throws IOException {

		l = new LoginPojo();
		WebElement email = l.getEmail();
		String emailData = excelData(excelPath, "Sheet1", 3, 0);
		fillTextBox(email, emailData);
	}

	@When("User enter login password")
	public void user_enter_login_password() throws IOException {

		l = new LoginPojo();
		WebElement password = l.getPassword();
		String passwordData = excelData(excelPath, "Sheet1", 4, 0);
		fillTextBox(password, passwordData);
	}

	@When("User click login")
	public void user_click_login() throws IOException {

		l = new LoginPojo();
		WebElement loginButton = l.getLoginButton();
		buttonClick(loginButton);

		screenShort(screenshotPath);
	}
	
	@When("User verification otp")
	public void user_verification_otp() throws InterruptedException {
	    
		Thread.sleep(10000);
		l = new LoginPojo();
		WebElement deviceVerification = l.getDeviceVerification();
		buttonClick(deviceVerification);
		
		
	}

	@When("User should navigate to dashboard")
	public void user_should_navigate_to_dashboard() {

		l = new LoginPojo();
	}

	@Then("Close the tab")
	public void close_the_tab() {

		// CloseBrowser();
	}

}
