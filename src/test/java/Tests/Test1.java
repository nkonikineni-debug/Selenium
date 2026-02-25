package Tests;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import Pages.LoginPage;

public class Test1 extends BaseTest {
ExtentTest test;
	LoginPage lp;
@Test
	void TC1()
	{
test=extent.createTest("This is TC1");
lp=new LoginPage(driver);
lp.getTitle();
lp.enterName();
test.pass("TC1 Pass");

	
}
@Test
void TC2()
{
test=extent.createTest("This is TC2");
lp=new LoginPage(driver);
lp.enteremail();
test.pass("TC2 Pass");
}
@Test
void TC3()
{
test=extent.createTest("This is TC3");
lp=new LoginPage(driver);
lp.enterPhone();
test.pass("TC3 Pass");
}
@Test
void TC4()
{
test=extent.createTest("This is TC4");
lp=new LoginPage(driver);
lp.clickFemale();
test.pass("TC4 Pass");
}
}