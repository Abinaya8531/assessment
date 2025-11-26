package org.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.ReusableClass;

public class LoginPojo extends ReusableClass {

	public LoginPojo() {

		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Log In']")
	private WebElement login;

	@FindBy(xpath = "//input[@type='email']")
	private WebElement email;

	@FindBy(xpath = "//input[@name='password']")
	private WebElement password;

	@FindBy(xpath = "//button[text()='Login']")
	private WebElement loginButton;
	
	@FindBy(xpath = "//button[text()='Verify']")
	private WebElement deviceVerification;
	
	
	
	

	public WebElement getDeviceVerification() {
		return deviceVerification;
	}

	public void setDeviceVerification(WebElement deviceVerification) {
		this.deviceVerification = deviceVerification;
	}

	public WebElement getLogin() {
		return login;
	}

	public void setLogin(WebElement login) {
		this.login = login;
	}

	public WebElement getEmail() {
		return email;
	}

	public void setEmail(WebElement email) {
		this.email = email;
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(WebElement password) {
		this.password = password;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public void setLoginButton(WebElement loginButton) {
		this.loginButton = loginButton;
	}

}
