package com.crm.webUtility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	WebDriver driver;

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	public void waitForTextElementsToBePresent(WebDriver driver, WebElement element,String s) {
		wait.until(ExpectedConditions.textToBePresentInElement(element, s));
	}
	public void waitForElementsToBePresent(WebDriver driver, WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element)).click();
	}

	public void waitForElementsToBeClickable(WebDriver driver, WebElement vendorsNavBtn) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(vendorsNavBtn)));
//		wait.until(ExpectedConditions.elementToBeClickable(vendorsNavBtn));
	}
	public void waitForElementsToBeClickableByLocator(WebDriver driver, WebElement vendorsNavBtn) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(vendorsNavBtn))).click();
	}

	public void waitForElementsToBeClickable1(WebDriver driver,WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void switchToTabOnUrl(WebDriver driver, String partialUrl) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();

		while (it.hasNext()) {
			String windowId = it.next();
			driver.switchTo().window(windowId);

			String actUrl = driver.getCurrentUrl();
			if (actUrl.contains(partialUrl)) {
				break;
			}
		}
	}

	public void switchToTabOnTitle(WebDriver driver,String partialTitle) {
		Set<String>  set = driver.getWindowHandles();
		Iterator<String> it= set.iterator();
		
		while(it.hasNext()) {
			String windowId =it.next();
			driver.switchTo().window(windowId);
			String actTitle = driver.getTitle();
			if(actTitle.contains(partialTitle)) {
				break;
			}
			
		}
		
	}

	public void switchToFrame(WebDriver driver,int index){
		driver.switchTo().frame(index);
	}
	public void switchToFrame(WebDriver driver,String nameId){
		driver.switchTo().frame(nameId);
	}
	public void switchToFrame(WebDriver driver,WebElement element){
		driver.switchTo().frame(element);
	}
	
	public void switchToAlertAndAccept(WebDriver driver) {
		wait.until(ExpectedConditions.alertIsPresent()).accept();
	}

	public void selectClass(WebElement eleName,String textToSearch) {
		Select sel = new Select(eleName);
		sel.selectByVisibleText(textToSearch);
	}
	
	public void selectClassByValue(WebElement eleName,String attributeValue) {
		Select sel = new Select(eleName);
		sel.selectByValue(attributeValue);
	}
	public void selectClass(WebElement eleName,int Index) {
		Select sel = new Select(eleName);
		sel.selectByIndex(Index);
	}
	public void actions(WebDriver driver,WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).click().perform();
	}

	public void waitForElementsToBeClickableByLocator(WebDriver driver, By contactsNavBtn) {
		wait.until(ExpectedConditions.elementToBeClickable(contactsNavBtn)).click();	
	}
}
