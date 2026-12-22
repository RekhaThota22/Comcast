package com.crm.listenerUtility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.webUtility.UtilityClassObject;

public class ListenerImpClass implements ITestListener, ISuiteListener {

	public ExtentTest test;
	public ExtentSparkReporter spark;
	public ExtentReports report;

	@Override
	public void onStart(ISuite suite) {

		System.out.println("Report Configuration");
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		spark = new ExtentSparkReporter("./AdvanceReports/report_" + time + ".html");
		spark.config().setDocumentTitle("CRM test suite Report");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.STANDARD);

		// add Env info and create test
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "CHROME-100");

	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Report Backup");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("=======" + result.getMethod().getMethodName() + "===Started===");
		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		UtilityClassObject.getTest().log(Status.PASS, result.getMethod().getMethodName() + "===Started===");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
//		System.out.println("=======" + result.getMethod().getMethodName() + "===Started===");
		
		String testName = result.getMethod().getMethodName();
		TakesScreenshot ts = (TakesScreenshot) UtilityClassObject.getDriver();
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		UtilityClassObject.getTest().addScreenCaptureFromBase64String(filepath, testName + "" + time);
		UtilityClassObject.getTest().log(Status.PASS, result.getMethod().getMethodName() + "===PASSED===");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		TakesScreenshot ts = (TakesScreenshot) UtilityClassObject.getDriver();
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		UtilityClassObject.getTest().addScreenCaptureFromBase64String(filepath, testName + "" + time);
		UtilityClassObject.getTest().log(Status.FAIL, result.getMethod().getMethodName() + "===FAILED===");
		
//		File src = ts.getScreenshotAs(OutputType.FILE);
////		File dest = new File("./Screenshots/"+testName+".png");
//		String time = new Date().toString().replace(" ", "_").replace(":", "_");
//		try {
//			FileUtils.copyFile(src,  new File("./Screenshots/"+testName+""+time+".png"));
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("=======" + result.getMethod().getMethodName() + "===skipped===");
	}

	
}
