package practice.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import practice.pageobjects.LoginPage;

public class BaseTest {
	public  WebDriver driver;
	public LoginPage lp;//making it class var helps to identify in other class
	public  WebDriver intializedriver() throws IOException {
	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\practice\\resource\\globaldata.properties");
	Properties prop = new Properties();
    prop.load(fis);
   String bname= prop.getProperty("browser");
    if(bname.contains("chrome")) {
    	//ChromeOptions cop = new ChromeOptions();
	WebDriverManager.chromedriver().setup();
	/*if(bname.contains("headless")) {
		cop.addArguments("headless");
	}
	driver = new ChromeDriver(cop);
	driver.manage().window().setSize(new Dimension(1920,1080));*/
	driver = new ChromeDriver();
	}
else if (bname.equalsIgnoreCase("firefox")) {
	WebDriverManager.firefoxdriver().setup();
	 driver = new FirefoxDriver();
	
}
else if (bname.equalsIgnoreCase("edge")) {
	WebDriverManager.edgedriver().setup();
	driver= new EdgeDriver();
	}
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.manage().window().maximize();
    return driver;
}
	@BeforeMethod(alwaysRun=true)
	public  LoginPage launchApplication() throws IOException {
		driver=intializedriver();
	 lp = new LoginPage(driver);
		lp.goTO();
		return lp;
	}
	
	// DATA FROM JSON FILE
	
	public List<HashMap<String,String>> jsontomap(String filepath) throws IOException {
		@SuppressWarnings("deprecation")
		String jsoncontent=FileUtils.readFileToString(new File(filepath),StandardCharsets.UTF_8);
	ObjectMapper om = new ObjectMapper();
	List<HashMap<String,String>> data=om.readValue(jsoncontent,new TypeReference<List<HashMap<String,String>>>(){});
	return data;
	}
	
	//SCREENSHOT 
	
	public String getscreenshot(String testname,WebDriver driver) throws IOException {

	    if(driver == null) {
	        System.out.println("Driver is null. Screenshot skipped.");
	        return null;
	    }try {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source =ts.getScreenshotAs(OutputType.FILE);
		File des = new File( System.getProperty("user.dir")+"//reports//"+testname+".png");
		FileUtils.copyFile(source, des);
		return System.getProperty("user.dir")+"//reports//"+testname+".png";
	    }catch(Exception e1) {
	    	System.out.println("Screenshot failed: Browser might already be closed");
	        return null;
	    }
	}
	@AfterMethod(alwaysRun=true)
	public void closebrowser() {
		driver.quit();
	}
	
	
	
	
}