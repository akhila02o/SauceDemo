package testPkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basePkg.Baseclass;

public class SdCartTest  extends Baseclass{
	
	
	@Test
	public void testcartclick() throws Exception
	{
		sdcart.cartclick();
		 Thread.sleep(2000);
	}
	
	@Test
	 public void Carttextverify()
	 {
		 boolean visible = sdcart.YourcartVisible();

		    System.out.println("Your Cart  visible: " + visible);

		    Assert.assertTrue(visible, "Your Cart text is NOT visible!");
		}
	
	

}
