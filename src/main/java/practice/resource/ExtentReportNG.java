package practice.resource;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {
	
public static  ExtentReports getreportObject() {
	String path = System.getProperty("user.dir")+"\\reports\\index.html";
	ExtentSparkReporter esr = new ExtentSparkReporter(path);
	esr.config().setReportName("ecommerce ");
	esr.config().setDocumentTitle("web automation");
	
	ExtentReports rep = new ExtentReports();
	rep.attachReporter(esr);
	rep.setSystemInfo("Tester","pavan");
	return rep;
}
}
