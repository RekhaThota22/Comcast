package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.crm.webUtility.WebDriverUtility;

public class Homepage extends WebDriverUtility {
	WebDriver driver;
	// creating webelements objects
	@FindBy(xpath = "//td[@class]/a[text()='Organizations']")
	private WebElement orgNavBtn;

	@FindBy(xpath = "//a[text() ='Contacts']")
	private WebElement contactsNavBtn;

	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement UserIcon;
	// a[@href='index.php?module=Users&action=Logout']
	@FindBy(xpath = "//a[@href='index.php?module=Users&action=Logout']")
	private WebElement signOutBtn;

	@FindBy(xpath = "//a[@href='index.php?module=Products&action=index']")
	private WebElement productsNavBtn;

	@FindBy(xpath = "//a[text()='More']")
	private WebElement moreNavBtn;

	@FindBy(name = "Vendors")
	private WebElement vendorsNavBtn;

	// Creating getters
	public WebElement getOrgNavBtn() {
		return this.orgNavBtn;
	}

	public WebElement getContactsNavBtn() {
		return this.contactsNavBtn;
	}

	public WebElement getUserIconBtn() {
		return this.UserIcon;
	}

	public WebElement getProductIconButton() {
		return this.productsNavBtn;
	}

	public WebElement getMoreButton() {
		return this.moreNavBtn;
	}

	// creating non-static methods for webelements actions
	public void navigateToOrg() {
		wu.waitForElementsToBeClickable(driver, orgNavBtn);
		orgNavBtn.click();
	}

	WebDriverUtility wu = new WebDriverUtility();

	public void navigateToContactsWait() {
		wu.waitForPageToLoad(driver);
//		wu.waitForElementsToBePresent(driver, contactsNavBtn);
		wu.waitForElementsToBeClickable(driver, contactsNavBtn);

	}

	public void navigatetoProducts() {
		productsNavBtn.click();
	}

	public void navigatetoVendors() {
		moreNavBtn.click();
		wu.waitForElementsToBeClickable(driver, vendorsNavBtn);
		vendorsNavBtn.click();
	}

	public void navigateToUserIcon(WebDriver driver) throws InterruptedException {
		wu.waitForElementsToBeClickable(driver, UserIcon);
		wu.actions(driver, UserIcon);
		wu.waitForElementsToBeClickable(driver, signOutBtn);
		signOutBtn.click();
		

	}

	public void navigateToContacts(WebDriver driver) {
        wu.waitForElementsToBeClickable(driver, getContactsNavBtn());
		getContactsNavBtn().click();
	}

	// creating constructor for initializing the elements
	public Homepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
