package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductInfoPage {
	@FindBy(className = "lvtHeaderText")
	private WebElement HeaderInfo;
	
	@FindBy(id = "dtlview_Product Name")
	private WebElement productNameInfo;

	
	public ProductInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getproductNameInfo() {
		return this.productNameInfo;
	}
	public WebElement getHeaderInfo() {
		return this.HeaderInfo;
	}

}
