package Scripts2;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage 
{
	DriverFactory factory;
	private WebDriver driver;
	protected Welcomepage Welcomepage;
	protected Signup Signup;
	protected Login Login;
	 @BeforeMethod
	  public void Browser()
	 {
		 factory = new DriverFactory();
	     driver = factory.browserInit("firefox");
		 Welcomepage = new Welcomepage(driver);
		 Signup = new Signup(driver);
		 Login = new Login(driver);
	 }

	 @AfterMethod
	 public void closeBrowser()
	 {
		 driver.quit();
	 }
	 }



