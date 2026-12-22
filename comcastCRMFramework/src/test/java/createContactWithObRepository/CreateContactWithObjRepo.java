package createContactWithObRepository;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.objectrepositoryutility.ContactInfoPage;
import com.comcast.crm.objectrepositoryutility.CreateContactPage;
import com.comcast.crm.objectrepositoryutility.CreateOrganizationPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.crm.comcast.baseClass.BaseClass;
import com.crm.excelUtility.ExcelUtility;
import com.crm.javaUtility.FetchDate;
import com.crm.javaUtility.JavaUtility;
import com.crm.webUtility.WebDriverUtility;
@Listeners(com.crm.listenerUtility.ListenerImpClass.class)
public class CreateContactWithObjRepo extends BaseClass {
	@Test(groups = { "smokeTest" })
	public void createContact() throws Exception {
		// Navigating to contacts
		Homepage ho = new Homepage(getDriver());
		ho.navigateToContacts(getDriver());

		JavaUtility ju = new JavaUtility();
		int randInt = ju.createRandomInteger(1000);
		WebDriverUtility wu = new WebDriverUtility();
		

		// Reading data from excel
		ExcelUtility eu = new ExcelUtility();
		String lastName = eu.getDataFromExcelFile("contact", 1, 2) + "_" + randInt;

		CreateContactPage co = new CreateContactPage(getDriver());
		co.createContact(lastName);

		// verify header msg expected Result
		ContactInfoPage ci = new ContactInfoPage(getDriver());
		String headerInfo = ci.getHeaderInfo().getText();
		String lastNameInfo = ci.getlastNameInfo().getText();
		boolean status1 =  headerInfo.contains(lastName);
		Assert.assertEquals(true,status1);
		Assert.assertEquals(lastName, lastNameInfo);
//		SoftAssert sAssert = new SoftAssert();
//		sAssert.assertEquals(lastName, lastNameInfo);
//		sAssert.assertAll();

		// verify Expected Result
//		if (headerInfo.contains(lastName)) {
//			System.out.println(lastName + " is created==Pass");
//		} else {
//			System.out.println(lastName + " is not created==Fail");
//		}
//		if (lastNameInfo.equals(lastName)) {
//			System.out.println(lastName + "is verified==Pass");
//		} else {
//			System.out.println(lastName + "is not verified==Fail");
//		}

	}

	@Test(groups = {"regressionTest"})
	public void createContactWithOrg() throws Exception {

		// fetching data from Excel and also Javautility

		JavaUtility ju = new JavaUtility();
		Homepage ho = new Homepage(getDriver());
		int randInt = ju.createRandomInteger(1000);
		String org1 = eu.getDataFromExcelFile("org", 1, 2) + "_" + randInt;
		CreateOrganizationPage co = new CreateOrganizationPage(getDriver());
		ho.navigateToOrg();
		co.createOrg(org1);
		OrganizationInfoPage oi = new OrganizationInfoPage(getDriver());
		
		String createdOrg = oi.getcreatedOrgName().getText();
		if (createdOrg.contains(org1)) {
			System.out.println(createdOrg + ": is verified");
		}
		wu.waitForTextElementsToBePresent(getDriver(),ho.getContactsNavBtn(),"Contacts");
		ho.navigateToContacts(getDriver());

		String lastName = eu.getDataFromExcelFile("contact", 1, 2) + "_" + randInt;
		CreateContactPage cc = new CreateContactPage(getDriver(), org1);
		String url = getDriver().getCurrentUrl();
		cc.createContact(lastName, url, org1);
		ContactInfoPage ci = new ContactInfoPage(getDriver());
		// verify header msg expected Result
		String headerInfo = ci.getHeaderInfo().getText();
		String actOrgName = ci.getactOrgName().getText();
		boolean status1 =  headerInfo.contains(lastName);
		Assert.assertEquals(true, status1);
		boolean status = actOrgName.contains(org1);
		Assert.assertEquals(true, status);
//		SoftAssert sAssert = new SoftAssert();
//		sAssert.assertEquals(true, status);
//		sAssert.assertAll();
//		
//		if (headerInfo.contains(lastName)) {
//			System.out.println(lastName + " is created==Pass");
//		} else {
//			System.out.println(lastName + " is not created==Fail");
//		}
//
//		// verify the ot=rgName info Expected result
//		if (actOrgName.contains(org1)) {
//			System.out.println(org1 + " information is verified== Pass");
//		} else {
//			System.out.println(org1 + "information is not verified==Fail");
//
//		}

	}

	@Test(groups = { "regressionTest" })
	public void createContactWithSupportDate() throws Exception {
		Homepage ho = new Homepage(getDriver());
		ho.navigateToContacts(getDriver());

		JavaUtility ju = new JavaUtility();
		int randInt = ju.createRandomInteger(1000);
		String lastName = eu.getDataFromExcelFile("contact", 1, 2) + "_" + randInt;

		CreateContactPage co = new CreateContactPage(getDriver());
		co.createContactWithSupportDate(lastName);
		ContactInfoPage ci = new ContactInfoPage(getDriver());

		// verify orgName info is Expected Result
		String actLastName = ci.getlastNameInfo().getText();
		if (actLastName.equals(lastName)) {
			System.out.println(lastName + "is verified==Pass");
		} else {
			System.out.println(lastName + "is not verified==Fail");
		}
		FetchDate fu1 = new FetchDate();

		String date = fu1.getCurrentDate();

		String endDate = fu1.dateAfterThirtyDays();

		// Verify the Support start date

		String endDateInfo = ci.getendDateInfo().getText();
		String actStartDate = ci.getstartDateInfo().getText();

		Assert.assertEquals(actStartDate, date);

		// SoftAssert sAssert = new SoftAssert();
		Assert.assertEquals(endDateInfo, endDate);
//		sAssert.assertEquals(endDateInfo, endDate);
//		sAssert.assertAll();
//		if (actStartDate.equals(date)) {
//			System.out.println(actStartDate + "is verified==Pass");
//		} else {
//			System.out.println(actStartDate + "is not verified==Fail");
//		}
//		// Verify the Support end date
//
//		if (endDateInfo.equals(endDate)) {
//			System.out.println(endDateInfo + "is verified==Pass");
//		} else {
//			System.out.println(endDateInfo + "is not verified==Fail");
//
//		}

	}
}
