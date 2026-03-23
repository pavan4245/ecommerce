package practice.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import practice.resource.ExtentReportNG;

public class Listeners extends BaseTest implements ITestListener{
	ExtentReports ext=ExtentReportNG.getreportObject();
ExtentTest test;
WebDriver driver;
ThreadLocal<ExtentTest> td = new ThreadLocal<ExtentTest>();
	@Override
	public void onTestStart(ITestResult result) {
		
	 test=	ext.createTest(result.getMethod().getMethodName());
	 td.set(test);// maps test to unique thread id ;
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		td.get().log(Status.PASS, "testpassed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		td.get().log(Status.FAIL, result.getThrowable());
		
			
			try {
				driver=(WebDriver) result.getTestClass()
						.getRealClass()
						.getField("driver")
						.get(result.getInstance());
				
				 } catch (Exception e1) {
				e1.printStackTrace();
			}
		String filepath;
			try {
				filepath = getscreenshot(result.getMethod().getMethodName(),driver);
				if(filepath!=null) {
			 td.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
			}}
			catch (IOException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ext.flush();
	}

}
