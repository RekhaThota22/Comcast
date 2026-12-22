package retryAnalyserPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class retrySimActivation {
@Test(retryAnalyzer = com.crm.listenerUtility.RetryImpClass.class)
public void simActivation() {
	System.out.println("execute simActivation");
	Assert.assertEquals("", "checking");
	System.out.println("Step1");
	System.out.println("Step2");
	System.out.println("Step3");
	System.out.println("Step4");
}
}
