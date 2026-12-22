package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {

	// creating elements for fetching headerInfo and created org
	@FindBy(xpath="//span[@class='dvHeaderText']")
	private WebElement headerInfo;
	
	@FindBy(id = "dtlview_Organization Name")
	private WebElement createdOrgName;
	
	@FindBy(id = "dtlview_Industry")
	private WebElement industry;
	
	@FindBy(id = "dtlview_Type")
	private WebElement type;
	
	@FindBy(id = "dtlview_Phone")
	private WebElement phone;
	//creating constructor
	public OrganizationInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//creating the getters
	public WebElement getIndustryInfo() {
		return industry;
		
	}
	public WebElement getHeaderInfo() {
		return headerInfo;
		
	}
	public WebElement getTypeInfo() {
		return type;
		
	}
	public WebElement getcreatedOrgName() {
		return createdOrgName;
	}
	public WebElement getPhoneInfo() {
		return phone;
		
	}
	

}
