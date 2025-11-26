package org.stepdefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.pom.RegistrationPojo;
import org.utilities.ReusableClass;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Registration extends ReusableClass {

	public static RegistrationPojo r;
	public static Robot ro;
	
	String excelPath = System.getProperty("user.dir") + "/TestData/data.xlsx";

	@Given("Configure the chrome browser")
	public void configure_the_chrome_browser() {
//		browserConfiguration();
//		maxWindow();
	}

	@When("Launch the url koinBX")
	public void launch_the_url_koinBX() {

		launchBrowser("https://koinbx.com/");

	}

	@When("User navigates to registrationpage")
	public void user_navigates_to_registrationpage() throws AWTException, InterruptedException {

		time(5000);

		ro = new Robot();
		r = new RegistrationPojo();

		ro.keyPress(KeyEvent.VK_ESCAPE);
		ro.keyRelease(KeyEvent.VK_ESCAPE);

		WebElement registration = r.getRegistration();
		buttonClick(registration);

	}

	@When("User select country")
	public void user_select_country() {
		
		implicitlyWaits(10);
		
		r = new RegistrationPojo();
		WebElement countryDropDown = r.getCountryDropDown();
		buttonClick(countryDropDown);
		
		WebElement usaCountry = r.getUsaCountry();
		buttonClick(usaCountry);

	}

	@When("User enter firstname")
	public void user_enter_firstname() throws IOException {

		r = new RegistrationPojo();
		WebElement firstName = r.getFirstName();
		String firstNameData = excelData(excelPath, "Sheet1", 0, 0);
		fillTextBox(firstName, firstNameData);
	}

	@When("User enter lastname")
	public void user_enter_lastname() throws IOException {

		r = new RegistrationPojo();
		WebElement lastName = r.getLastName();
		String lastNameData = excelData(excelPath, "Sheet1", 1, 0);
		fillTextBox(lastName, lastNameData);
	}

	@When("User enter mobile number")
	public void user_enter_mobile_number() throws IOException {

		r = new RegistrationPojo();
		WebElement mobile = r.getMobile();
		String mobileData = excelData(excelPath, "Sheet1", 2, 0);
		fillTextBox(mobile, mobileData);
	}

	@When("User enters email")
	public void user_enters_email() throws IOException {

		r = new RegistrationPojo();
		WebElement emailField = r.getEmailField();
		String emailData = excelData(excelPath, "Sheet1", 3, 0);
		fillTextBox(emailField, emailData);
	}

	@When("User enters password")
	public void user_enters_password() throws IOException {

		r = new RegistrationPojo();
		WebElement passwordField = r.getPasswordField();
		String passwordData = excelData(excelPath, "Sheet1", 4, 0);
		fillTextBox(passwordField, passwordData);
	}

	@When("User enters confrim password")
	public void user_enters_confrim_password() throws IOException {

		r = new RegistrationPojo();
		WebElement confrimPasswordField = r.getConfrimPasswordField();
		String confrimPasswordData = excelData(excelPath, "Sheet1", 4, 0);
		fillTextBox(confrimPasswordField, confrimPasswordData);
	}

	@When("user accepts terms and conditions")
	public void user_accepts_terms_and_conditions() {

		r = new RegistrationPojo();

		WebElement checkBoxTerms = r.getCheckBoxTerms();
		JavascriptExecutor("arguments[0].scrollIntoView(true)", checkBoxTerms);
		buttonClick(checkBoxTerms);

	}

	@When("User Click submit button")
	public void user_Click_submit_button() {

		r = new RegistrationPojo();
		WebElement submitButton = r.getSubmitButton();
		buttonClick(submitButton);
	}

	@When("OTP page should be displayed")
	public void otp_page_should_be_displayed() throws InterruptedException {
//
//		time(10000);
//
//		r = new RegistrationPojo();
//
//		WebElement otpSignup = r.getOtpSignup();
//		buttonClick(otpSignup);
//
	}

	@Then("Close the page")
	public void close_the_page() {
		// CloseBrowser();
	}

}
