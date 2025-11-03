package Scripts2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login
{

@FindBy(xpath = "//input[@id='id_gender1']")
private WebElement  gen;

@FindBy(xpath = "//input[@id='password']")
private WebElement  psw;




@FindBy(id  = "days")
private WebElement day;

@FindBy(id  = "months")
private WebElement mon ;

@FindBy(id  = "years")
private WebElement yes ;



@FindBy(id = "newsletter")
private WebElement nl ;

@FindBy(id = "optin")
private WebElement op ;

@FindBy(id = "first_name")
private WebElement fn ;

@FindBy(id = "last_name")
private WebElement ln ;

@FindBy(id = "company")
private WebElement co ;


@FindBy(id = "address1")
private WebElement add1;


@FindBy(id = "address2")
private WebElement add2 ;


@FindBy(id = "state")
private WebElement st ;


@FindBy(id = "city")
private WebElement ct ;

@FindBy(id = "zipcode")
private WebElement zc ;

@FindBy(id = "mobile_number")
private WebElement  mn;

@FindBy(xpath = "//button[@data-qa='create-account']")
private WebElement ca ;
 
Login(WebDriver driver)
{
	PageFactory.initElements(driver, this);
}
public void enterid_gender1()
{
	gen.click();
}
public void enterepassword()
{
	psw.sendKeys("Kamal@12");
}




public void entereday()
{
	day.sendKeys("1");
}
public void enteremonth()
{
	mon.sendKeys("june");
}
public void enteryears()
{
	yes.sendKeys("2001");
}
public void enternewsletter()
{
	nl.click();
}
public void enteroptin()
{
	op.click();
}
public void enterfirstname()
{
	fn.sendKeys("Kamal");
}
public void enterlastname()
{
	ln.sendKeys("G");
}
public void entercompany()
{
	co.sendKeys("Quest");
}

public void enteraddress1()
{
	add1.sendKeys("peenya 2nd stage");
}


public void enteraddress2()
{
	add2.sendKeys("st marys church colony");
}


public void entercountry()
{
	co.sendKeys("india");
}


public void enterstate()
{
	st.sendKeys("Karnataka");
}
public void entercity()
{
	ct.sendKeys("Bengaluru");
}

public void enterzip()
{
	zc.sendKeys("560058");
}

public void entermobile()
{
	mn.sendKeys("6364166743");
}
public void createacc()
{
	ca.click();
}
}