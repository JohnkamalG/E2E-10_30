package Scripts2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Welcomepage
{
	@FindBy(xpath = "//a[@class='btn btn-primary']")
	private WebElement btn ;

	@FindBy(xpath = "//a[@href='/delete_account']")
	private WebElement da ;

	@FindBy(xpath = "//a[@data-qa='continue-button']")
	private WebElement btn1 ;
	 
	Welcomepage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void btnpri()
	{
		btn.click();
	}
		public void deleteacc()
		{
			da.click();
		}
		public void pribtn()
		{
			btn1.click();
		}
		}







