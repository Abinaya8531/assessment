package org.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.ReusableClass;

public class RegistrationPojo extends ReusableClass {

	public RegistrationPojo() {

		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Register']")
	private WebElement registration;

	@FindBy(xpath = "//input[@name='first_name']")
	private WebElement firstName;

	@FindBy(xpath = "//input[@placeholder='Last Name *']")
	private WebElement lastName;

	@FindBy(xpath = "//div[@class='select__indicators css-1wy0on6']")
	private WebElement countryDropDown;

	@FindBy(xpath = "//input[@name='phoneno']")
	private WebElement mobile;

	@FindBy(xpath = "//input[@type='email']")
	private WebElement emailField;

	@FindBy(xpath = "//input[@name='password']")
	private WebElement passwordField;

	@FindBy(xpath = "//input[@placeholder='Confirm Password *']")
	private WebElement confrimPasswordField;

	@FindBy(xpath = "//input[@type='checkbox']")
	private WebElement checkBoxTerms;

	@FindBy(xpath = "//button[text()='Submit']")
	private WebElement otpSignup;

	@FindBy(xpath = "//button[text()='Register']")
	private WebElement submitButton;
	
	@FindBy(xpath = "//div[text()='AUSTRALIA - 61']")
	private WebElement usaCountry;
	
	
	
	
	
	

	public WebElement getUsaCountry() {
		return usaCountry;
	}

	public void setUsaCountry(WebElement usaCountry) {
		this.usaCountry = usaCountry;
	}

	public WebElement getOtpSignup() {
		return otpSignup;
	}

	public void setOtpSignup(WebElement otpSignup) {
		this.otpSignup = otpSignup;
	}

	public WebElement getRegistration() {
		return registration;
	}

	public void setRegistration(WebElement registration) {
		this.registration = registration;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public void setFirstName(WebElement firstName) {
		this.firstName = firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public void setLastName(WebElement lastName) {
		this.lastName = lastName;
	}

	public WebElement getCountryDropDown() {
		return countryDropDown;
	}

	public void setCountryDropDown(WebElement countryDropDown) {
		this.countryDropDown = countryDropDown;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public void setMobile(WebElement mobile) {
		this.mobile = mobile;
	}

	public WebElement getEmailField() {
		return emailField;
	}

	public void setEmailField(WebElement emailField) {
		this.emailField = emailField;
	}

	public WebElement getPasswordField() {
		return passwordField;
	}

	public void setPasswordField(WebElement passwordField) {
		this.passwordField = passwordField;
	}

	public WebElement getConfrimPasswordField() {
		return confrimPasswordField;
	}

	public void setConfrimPasswordField(WebElement confrimPasswordField) {
		this.confrimPasswordField = confrimPasswordField;
	}

	public WebElement getCheckBoxTerms() {
		return checkBoxTerms;
	}

	public void setCheckBoxTerms(WebElement checkBoxTerms) {
		this.checkBoxTerms = checkBoxTerms;
	}

	public WebElement getSubmitButton() {
		return submitButton;
	}

	public void setSubmitButton(WebElement submitButton) {
		this.submitButton = submitButton;
	}

}
