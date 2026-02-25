package Tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {
	WebDriver driver;
	public ExtentSparkReporter sparkreporter;
	public ExtentReports extent;
	
	@BeforeSuite
	public void reportSetup()
	{
		//sparkreporter=new ExtentSparkReporter(System.getProperty("user.dir")+"reports/report.html");
		sparkreporter=new ExtentSparkReporter("C:/Users/srivi/OneDrive/Desktop/Nagamani/Selenium/SelART/report.html");
		
		extent=new ExtentReports();
		extent.attachReporter(sparkreporter);
		
	}
/*	@Parameters({"baseurl","browser"})
	@BeforeClass
	public void setup(String baseurl,String browser)
	{
		//  System.setProperty("webdriver.chrome.driver", "C:/Users/srivi/OneDrive/Desktop/Nagamani/Selenium/Art1/chromedriver.exe");
if(browser.equalsIgnoreCase("chrome"))
{
	 driver=new ChromeDriver();
}
	 driver.manage().window().maximize();
	// driver.get("https://testautomationpractice.blogspot.com/");
	 driver.get(baseurl);
	}
*/
	@BeforeClass
	public void setup()
	{
		//  System.setProperty("webdriver.chrome.driver", "C:/Users/srivi/OneDrive/Desktop/Nagamani/Selenium/Art1/chromedriver.exe");

	 driver=new ChromeDriver();

	 driver.manage().window().maximize();
	 driver.get("https://testautomationpractice.blogspot.com/");

	}
@AfterSuite
	public void teardown()
	{
		extent.flush();
	}
}
