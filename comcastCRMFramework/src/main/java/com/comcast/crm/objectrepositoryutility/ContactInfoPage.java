package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPage {

	@FindBy(className ="dvHeaderText")
	private WebElement headerInfo;
	
	@FindBy(xpath="//span[@id = 'dtlview_Last Name']")
	private WebElement lastNameInfo;
	
	@FindBy(xpath = "//td[@id = 'mouseArea_Organization Name']")
	private WebElement actOrgName;
	
	@FindBy(xpath = "//span[@id='dtlview_Support Start Date']")
	private WebElement startDateInfo;
	
	@FindBy(xpath = "//span[@id='dtlview_Support End Date']")
	private WebElement endDateInfo;
	
	public ContactInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	//creating the getters
	public WebElement getendDateInfo() {
		return endDateInfo;
		
	}
	public WebElement getstartDateInfo() {
		return startDateInfo;
		
	}
	public WebElement getlastNameInfo() {
		return lastNameInfo;
		
	}
	public WebElement getHeaderInfo() {
		return headerInfo;
	}
	

	public WebElement getactOrgName() {
		return actOrgName;
		
	}

	
}
