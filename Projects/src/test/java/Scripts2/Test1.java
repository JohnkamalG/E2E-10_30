package Scripts2;

import org.testng.annotations.Test;

public class Test1 extends Test2
{
	@Test
public void login()
{
	Login lg = new Login(driver);
	
	lg.enterid_gender1();
	lg.enterepassword();
	lg.entereday();
	lg.enteremonth();
	lg.enteryears();
	lg.enternewsletter();
	lg.enteroptin();
	lg.entercompany();
	lg.enterfirstname();
	lg.enterlastname();
	lg.enteraddress1();
	lg.enteraddress2();
	lg.entercountry();
	lg.enterstate();
	lg.entercity();
	lg.enterzip();
	lg.entermobile();
	lg.createacc();

}
}
