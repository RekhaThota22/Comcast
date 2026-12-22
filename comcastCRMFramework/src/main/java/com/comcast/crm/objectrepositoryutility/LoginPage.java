package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.mysql.cj.jdbc.Driver;

import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver ;
    @FindBy(name="user_name")
	private WebElement username;
    
    @FindBy(name="user_password")
    private WebElement userpwd;
    
    @FindBy(xpath = "//input[@id='submitButton']")
    private WebElement loginbtn;
    
    public LoginPage(WebDriver driver) {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
    
    public WebElement getUserName() {
    	return this.username;
    }
    
    public WebElement getPassword() {
    	return this.userpwd;
    }
    
    public WebElement getLoginBtn() {
    	return this.loginbtn;
    }
    
    public void loginToApp(String url,String uN,String pd) { //lp.loginToApp("admin","admin")
    	driver.get(url);
    	username.sendKeys(uN);
    	userpwd.sendKeys(pd);
    	loginbtn.click();
    }
}
