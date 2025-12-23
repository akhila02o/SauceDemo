package testPkg;

import org.testng.annotations.Test;

import basePkg.Baseclass;

public class SdCheckoutTest extends Baseclass {
	
	
	@Test(priority=1)
	public void testCheckout() throws Exception
	{
		sdcheck.CheckoutClick();
		 Thread.sleep(2000);
	}

	
	@Test(priority=2)
	
	public void Checkouttest() throws Exception {


		sdcheck.sentvalues("Aztrid ", "Shie","12345");
        Thread.sleep(2000);
	}
	
	
	@Test(priority=3)
	
	public void continuebuttonclicktest() throws Exception
	{
		sdcheck.Continueclick();
		 Thread.sleep(2000);
	}
	
	@Test(priority=4)
	
	public void finishbuttonclicktest() throws Exception
	{
		sdcheck.Finishclick();
		 Thread.sleep(2000);
	}
	
@Test(priority=5)
	
	public void backhomebuttonclicktest() throws Exception
	{
		sdcheck.Backhomeclick();
		 Thread.sleep(2000);
	}
}
