package Scripts2;

import org.testng.annotations.Test;

public class Test2 extends GenricScripts
{
	@Test
public void Signup()
{
	Scripts2.Signup Sg = new Signup(driver);
	Sg.signup();
	Sg.entername();
	Sg.enteremail();
	Sg.entersubmit();

	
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

	Welcomepage Wl = new Welcomepage(driver);
	Wl.btnpri();
	Wl.deleteacc();
	Wl.pribtn();
}
}
