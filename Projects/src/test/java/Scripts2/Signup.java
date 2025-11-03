package Scripts2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signup 
{
	@FindBy(xpath = "//a[@href='/login']")
	private WebElement log;

	@FindBy(xpath = "//input[@name='name']")
	private WebElement name;

	@FindBy(xpath =  "//input[@data-qa='signup-email']")
	private WebElement email;

	@FindBy(xpath  = "//button[@data-qa='signup-button']")
	private WebElement  sub;
	
	Signup(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public void signup()
	{
		log.click();
	}
	public void entername()
	{
		name.sendKeys("Kamal");
	}
	public void enteremail()
	{
		email.sendKeys("kevin12@gmail.com");
	}
	public void entersubmit()
	{
		sub.click();
	}
}
