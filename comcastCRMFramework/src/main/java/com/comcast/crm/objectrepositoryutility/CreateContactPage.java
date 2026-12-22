package com.comcast.crm.objectrepositoryutility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.javaUtility.FetchDate;
import com.crm.webUtility.WebDriverUtility;

public class CreateContactPage {
	WebDriver driver;
	@FindBy(xpath = "//a[@href='index.php?module=Contacts&action=EditView&return_action=DetailView&parenttab=Marketing']")
	private WebElement createContactIcon;
	FetchDate fu = new FetchDate();
	String date = fu.getCurrentDate();
	String endDate = fu.dateAfterThirtyDays();

	@FindBy(xpath="//input[@name = 'lastname']")
	private WebElement lastName;

	@FindBy(xpath ="//input[@name = 'support_start_date']")
	private WebElement startDate;

	public WebElement getstartDate() {
		return this.startDate;
	}

	@FindBy(xpath = "//input[@name = 'support_end_date']")
	private WebElement supportEndDate;

	public WebElement getsupportEndDate() {
		return this.supportEndDate;
	}

	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
	private WebElement existingOrg;

	@FindBy(name = "search_text")
	private WebElement search_text;

	private String org1;

	public WebElement getlastName() {
		return this.lastName;
	}

	public WebElement getexistingOrg() {
		return this.existingOrg;
	}

	public CreateContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public CreateContactPage(WebDriver driver, String org1) {
		this.driver = driver;
		this.org1 = org1;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveBtn;

	@FindBy(name = "search")
	private WebElement search;
	WebDriverUtility wu = new WebDriverUtility();

	public void createContact(String name) throws Exception {
		createContactIcon.click();
		wu.waitForElementsToBePresent(driver, lastName);
		lastName.sendKeys(name);
		saveBtn.click();
	}
	
	public void createContact(String name, String url, String org) throws Exception {
		createContactIcon.click();
		wu.waitForElementsToBePresent(driver, lastName);
		lastName.sendKeys(name);
		wu.waitForElementsToBeClickable(driver, existingOrg);
		existingOrg.click();
		// Fetching the window handles
		wu.switchToTabOnUrl(driver, "module=Accounts");
		search_text.sendKeys(org);
		search.click();
		driver.findElement(By.xpath("//a[contains(text(),'" + org1 + "')]")).click();
		// switch to parent window
		wu.switchToTabOnUrl(driver, "Contacts&action");
		saveBtn.click();
	}

	public void createContactWithSupportDate(String name) throws InterruptedException {
		createContactIcon.click();
		wu.waitForElementsToBePresent(driver, lastName);
		lastName.sendKeys(name);
		startDate.sendKeys(date);
		supportEndDate.clear();
		supportEndDate.sendKeys(endDate);
		saveBtn.click();
	}

}
