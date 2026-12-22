package asserts_practice;

import static org.testng.Assert.assertEquals;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Asserts1 {
@Test
public void homepageTest(Method mtd) {
	
	System.out.println(mtd.getName() + " started");
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("http://localhost:8888");
	String expectedTitle ="Home";
	
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("admin");
	driver.findElement(By.id("submitbutton")).click();
	String actTitle = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
	
	Assert.assertEquals(actTitle, expectedTitle);
	System.out.println(mtd.getName() + " : end");
	
	
}
@Test
public void homepageLogotest(Method mtd) {
	
	System.out.println(mtd.getName() + " started");
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("http://localhost:8888");
	
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("admin");
	driver.findElement(By.id("submitbutton")).click();
	boolean actTitle = driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isEnabled();
	
	Assert.assertTrue(actTitle);
	System.out.println(mtd.getName() + " : end");
	
	
}
}
