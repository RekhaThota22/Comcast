package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewProductPage {
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createProductICon;
	
	@FindBy(xpath = "//input[@name='productname']")
	private WebElement productname;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	public WebElement getcreateProductICon() {	
		return this.getcreateProductICon();
	}
	public WebElement getproductname() {
		return this.productname;
	}
	public CreateNewProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void createProductName(String productName) {
		this.createProductICon.click();
		this.productname.sendKeys(productName);
		saveBtn.click();
	}
	
	
}
