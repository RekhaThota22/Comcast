package com.crm.comcast.baseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.crm.excelUtility.ExcelUtility;
import com.crm.fileUtility.FileUtilty;
import com.crm.webUtility.UtilityClassObject;
import com.crm.webUtility.WebDriverUtility;

public class BaseClass {
	public WebDriver driver;
//	public static WebDriver sdriver;
	public FileUtilty fu = new FileUtilty();
	public ExcelUtility eu = new ExcelUtility();

	public WebDriverUtility wu = new WebDriverUtility();

	public WebDriver getDriver() {
		return UtilityClassObject.getDriver();
	}
	@BeforeSuite(groups = {"smokeTest","regressionTest"})
	public void configBeforeSuite() {
		System.out.println("===Connected To DataBase===");
	}
//     @Parameters("BROWSER")
	@BeforeClass(groups = {"smokeTest","regressionTest"})
     
//	public void configBeforeClass(String BROWSER) throws Exception {
	public void configBeforeClass() throws Exception {	
	System.out.println("Launch the Browser");
//		String browser = BROWSER;
		String browser =fu.getDataFromPropertyFile("browser");
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}
//		sdriver = driver;
		UtilityClassObject.setDriver(driver);
		getDriver().manage().window().maximize();
	}

	@BeforeMethod(groups = {"smokeTest","regressionTest"})
	public void configBeforeMethod() throws Exception {
		System.out.println("Login");
		   
		String url = fu.getDataFromPropertyFile("url");
		String username = fu.getDataFromPropertyFile("username");
		String password = fu.getDataFromPropertyFile("password");
		LoginPage lp = new LoginPage(getDriver());
		lp.loginToApp(url, username, password);

	}

	@AfterMethod(groups = {"smokeTest","regressionTest"})
	public void configAfterMethod() throws InterruptedException {
		System.out.println("Logout");
		Homepage hp = new Homepage(getDriver());
		hp.navigateToUserIcon(getDriver());
         
	}

	@AfterClass(groups = {"smokeTest","regressionTest"})
	public void configAfterClass() throws InterruptedException {
		System.out.println("Closing the Browser");
		getDriver().quit();
	}

	@AfterSuite(groups = {"smokeTest","regressionTest"})
	public void configAfterSuite() {
		System.out.println("===Disconnected  DataBase===");
	}
}
