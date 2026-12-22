package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VendorInfoPage {

	@FindBy(xpath = "//span[@id = 'dtlview_Vendor Name']")
	private WebElement vendorNameInfo;
	
	public VendorInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getvendorNameInfo() {
		return this.vendorNameInfo;
	}
	
}
