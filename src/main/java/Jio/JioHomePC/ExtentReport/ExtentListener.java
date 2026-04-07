package Jio.JioHomePC.ExtentReport;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ExtentListener extends ConfigureExtent implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
	    ExtentManager.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
	    ExtentTest test = ExtentManager.getTest();
	    if (test == null) return;

	    test.log(Status.FAIL, result.getThrowable());
	    Extent_Logger.attachScreenshot();
	}

	@Override
	public void onFinish(ITestContext context) {
	    ConfigureExtent.getInstance().flush();
	    ExtentManager.unload();
	}
}
	
	
