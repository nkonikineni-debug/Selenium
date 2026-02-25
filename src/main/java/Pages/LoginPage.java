package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage 
{
	WebDriver driver;
	WebDriverWait wait;
	public LoginPage(WebDriver driver)
	{
		//super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy(xpath="//input[@id='name']")
	WebElement txtName;
	@FindBy(id="email")
	WebElement txtemail;
	@FindBy(id="phone")
	WebElement txtphone;
	@FindBy(id="female")
	WebElement chkfemale;
	/*public void openApp()
	{
		driver.get("https://testautomationpractice.blogspot.com/");
	
	}*/
	public void enterName()
	{
		wait.until(ExpectedConditions.visibilityOf(txtName));
		txtName.sendKeys("SampleText");
	}
	public void enteremail()
	{
		wait.until(ExpectedConditions.visibilityOf(txtemail));
		txtemail.sendKeys("abc@gmail.com");
	}
	public void clickFemale()
	{
		wait.until(ExpectedConditions.visibilityOf(chkfemale));
		chkfemale.click();
	}
	public void enterPhone()
	{
		wait.until(ExpectedConditions.visibilityOf(txtphone));
		txtphone.sendKeys("1234896789");
	}
	public void getTitle()
	{
		System.out.println(driver.getTitle());
	}
}