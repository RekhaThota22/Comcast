package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageOrange {

	WebDriver driver;
	@FindBy(name = "password")
	private WebElement password;

	@FindBy(name = "username")
	private WebElement username;

	public LoginPageOrange(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getPassword() {
		return this.password;
	}

	public WebElement getUsername() {
		return this.username;
	}

	public void assignValues(String un, String pwd) {
		username.sendKeys(un);
		password.sendKeys(pwd);
	}

}
