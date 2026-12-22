package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewVendorPage {
	
@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
private WebElement createNavBtn;
@FindBy(name = "vendorname")
private WebElement vendorName;
@FindBy(xpath = "//input[@title='Save [Alt+S]']")
private WebElement saveBtn;
public WebElement getVendorname() {
	return this.vendorName;
}

public CreateNewVendorPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void createVendor(String vdrName) {
	this.createNavBtn.click();
	this.vendorName.sendKeys(vdrName);
	this.saveBtn.click();
	
}
}
