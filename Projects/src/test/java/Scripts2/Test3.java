package Scripts2;
import org.testng.annotations.Test;
public class Test3 extends Test1

	{
		@Test
	public void welcomepage()
	{
		Welcomepage Wl = new Welcomepage(driver);
		Wl.btnpri();
		Wl.deleteacc();
		Wl.pribtn();
	}
	}


