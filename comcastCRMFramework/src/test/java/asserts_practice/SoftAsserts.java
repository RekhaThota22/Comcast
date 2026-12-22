package asserts_practice;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsserts {

@Test
public void homepageTest(Method mtd) {
	
	System.out.println(mtd.getName() + " started");
	System.out.println("Step-1");
	SoftAssert assertObj = new SoftAssert();
	System.out.println("Step-2");
	assertObj.assertEquals("Home", "HomePage");
	System.out.println("Step-3");
	assertObj.assertAll();//if we dont use this test will pass
	System.out.println(mtd.getName() + " : end");
	
	
}
@Test
public void homepageLogotest(Method mtd) {
	
	System.out.println(mtd.getName() + " started");
	System.out.println("Step-1");
	SoftAssert assertObj = new SoftAssert();
	System.out.println("Step-2");
	assertObj.assertTrue(true);
	System.out.println("Step-3");
	System.out.println(mtd.getName() + " : end");
	
}
}
