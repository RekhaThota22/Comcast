package cretaeOrganizationWithObRepository;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.objectrepositoryutility.CreateOrganizationPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.crm.comcast.baseClass.BaseClass;
import com.crm.excelUtility.ExcelUtility;
import com.crm.javaUtility.JavaUtility;
import com.crm.webUtility.UtilityClassObject;

@Listeners(com.crm.listenerUtility.ListenerImpClass.class)
public class CreateOrgWithObjRepository extends BaseClass {
	@Test(groups = { "smokeTest" })
	public void createOrganization() throws Exception {

		// fetching the homepage repo instance and navigating to org

		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");
		Homepage hp = new Homepage(getDriver());
		hp.navigateToOrg();

		// Reading data from Excel utility file
		UtilityClassObject.getTest().log(Status.INFO, "read data from excel");
		String org1 = eu.getDataFromExcelFile("org", 1, 2);

		// extracting random num
		JavaUtility ju = new JavaUtility();
		int randInt = ju.createRandomInteger(1000);

		// creating org name using org1 and randInt
		String orgName = org1 + "_" + randInt;

		// fetching the Createorganization repo and creating the org
		CreateOrganizationPage co = new CreateOrganizationPage(getDriver());
		UtilityClassObject.getTest().log(Status.INFO, orgName + "===>create a new Org");
		co.createOrg(orgName);

		// validating the orgTest case:
		// verify header orgName info Expected Result
		OrganizationInfoPage oInfo = new OrganizationInfoPage(getDriver());
		wu.waitForElementsToBePresent(driver, oInfo.getHeaderInfo());
		String headerInfo = oInfo.getHeaderInfo().getText();

		if (headerInfo.contains(orgName)) {
			System.out.println(orgName + "is created==Pass");
		} else {
			System.out.println(orgName + "is not created==Fail");
		}

		// verify header orgName info Expected Result
		String actOrgName = oInfo.getcreatedOrgName().getText();
		if (actOrgName.contains(actOrgName)) {
			System.out.println(orgName + "is created==Pass");
		} else {
			System.out.println(orgName + "is not created==Fail");
		}
	}

	@Test(groups = { "regressionTest" })
	public void createOrgWithIndustry() throws Exception {

		// navigating to home page
		Homepage ho = new Homepage(getDriver());

		ho.navigateToOrg();

		// Fetching data from excel data
		ExcelUtility eu = new ExcelUtility();

		// Rand int generation using the java utility file
		JavaUtility ju = new JavaUtility();
		int randint = ju.createRandomInteger(1000);

		// using both excel data and javaUtil data
		String org1 = eu.getDataFromExcelFile("org", 4, 2) + "_" + randint;
		String industry = eu.getDataFromExcelFile("org", 4, 3);
		String type = eu.getDataFromExcelFile("org", 4, 4);

		// create org with industry
		CreateOrganizationPage co = new CreateOrganizationPage(getDriver());
		co.createOrg(org1, industry, type);

		// verify header msg expected Result
		OrganizationInfoPage oInfo = new OrganizationInfoPage(getDriver());
		wu.waitForElementsToBePresent(getDriver(), oInfo.getHeaderInfo());
		String headerInfo = oInfo.getHeaderInfo().getText();

		String industryInfo = oInfo.getIndustryInfo().getText();
		String typeInfo = oInfo.getTypeInfo().getText();

		if (headerInfo.contains(org1)) {
			System.out.println(org1 + "is created==Pass");
		} else {
			System.out.println(org1 + "is not created==Fail");
		}
		// verifying the industries and type info after saving

		if (industryInfo.equals(industry)) {
			System.out.println(industry + " : information is verified==> Pass");
		} else {
			System.out.println(industry + " : information is not verified==> Fail");
		}

		if (typeInfo.contains(type)) {
			System.out.println(type + " : information is verified==> Pass");
			;
		} else {
			System.out.println(type + " : information is not verified==> Fail");
			;
		}

	}

	@Test(groups = { "regressionTest" })
	public void createOrgWithPhoneNumber() throws Exception {
		Homepage ho = new Homepage(getDriver());
		ho.navigateToOrg();

		// Fetching data from excel data
		ExcelUtility eu = new ExcelUtility();

		// Rand int generation using the java utility file
		JavaUtility ju = new JavaUtility();
		int randint = ju.createRandomInteger(1000);

		// using both excel data and javaUtil data
		String org1 = eu.getDataFromExcelFile("org", 4, 2) + "_" + randint;
		String phnNum = eu.getDataFromExcelFile("org", 7, 3);
		CreateOrganizationPage co = new CreateOrganizationPage(getDriver());
		co.createOrg(org1, phnNum);
		// creating orgInfo repo instance
		OrganizationInfoPage oi = new OrganizationInfoPage(getDriver());
		wu.waitForElementsToBePresent(getDriver(), oi.getHeaderInfo());
		String headerInfo = oi.getHeaderInfo().getText();
		String phonenumInfo = oi.getPhoneInfo().getText();
		// verify header msg expected Result

		if (headerInfo.contains(org1)) {
			System.out.println(org1 + "is created==Pass");
		} else {
			System.out.println(org1 + "is not created==Fail");
		}
		if (phonenumInfo.equals(phnNum)) {
			System.out.println(phonenumInfo + " is verified ==>Pass");
		} else {
			System.out.println(phonenumInfo + " is not verified ==>Fail");
		}
	}
}
