package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import com.crm.webUtility.WebDriverUtility;

public class CreateOrganizationPage {
	WebDriver driver;
	
	@FindBy(xpath="//a[@href='index.php?module=Accounts&action=EditView&return_action=DetailView&parenttab=Marketing']")
	private WebElement createOrgIcon;
	
	@FindBy(name = "accountname")
	private WebElement orgName;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;

	@FindBy(name = "industry")
	private WebElement industryName;
	
	@FindBy(name = "accounttype")
	private WebElement accounttype;
	
	@FindBy(id = "phone")
	private WebElement phoneNum;
	
	public CreateOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateOrgIcon() {
		return this.createOrgIcon;
	}
	public WebElement getOrgName() {
		return this.orgName;
	}

	public WebElement getSaveBtn() {
		return this.saveBtn;
	}
	public WebElement getindustryName() {
		return this.industryName;
	}
	public WebElement getTypeName() {
		return this.accounttype;
	}
	public WebElement getPhoneNum() {
		return this.phoneNum;
	}
	
	WebDriverUtility wu = new WebDriverUtility();
	
	public void createOrg(String name) throws Exception {
		createOrgIcon.click();
		wu.waitForElementsToBePresent(driver, orgName);
		orgName.sendKeys(name);
		wu.waitForElementsToBeClickable(driver, saveBtn);
		saveBtn.click();
	
	}
	public void createOrg(String name,String industry,String type) throws Exception {
		createOrgIcon.click();
		wu.waitForElementsToBePresent(driver, orgName);
		orgName.sendKeys(name);
		wu.waitForElementsToBeClickable(driver, industryName);
		wu.selectClass(industryName,industry);
		wu.waitForElementsToBeClickable(driver, accounttype);
		wu.selectClass(accounttype,type);
		saveBtn.click();
	}


	public void createOrg(String name,String phoneNo) throws Exception {
		createOrgIcon.click();
		wu.waitForElementsToBePresent(driver, orgName);
		orgName.sendKeys(name);
		wu.waitForElementsToBeClickable(driver, phoneNum);
		phoneNum.sendKeys(phoneNo);
		saveBtn.click();
	}
	
	

}
