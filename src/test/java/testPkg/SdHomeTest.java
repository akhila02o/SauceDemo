package testPkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basePkg.Baseclass;

public class SdHomeTest extends Baseclass {

	
	
	 @Test(priority=1)
	    public void verifyHomePageTitle() {
	        String expectedTitle = "Swag Labs";
	        String actualTitle = sdhome.hometitleverify();
	        Assert.assertEquals(actualTitle, expectedTitle, "Home page title mismatch!");
	       
	    }
	 
	 @Test(priority=2)
	 public void textverify()
	 {
		 boolean visible = sdhome.isSwagLabsVisible();

		    System.out.println("Swag Labs visible: " + visible);

		    Assert.assertTrue(visible, "Swag Labs text is NOT visible!");
		}
	 
	 @Test(priority=3)
	 public void DropdownList() throws Exception
	 {
		 sdhome.selectByIndex(2);
		 Thread.sleep(2000);
	 }
	 
	 @Test(priority=4)
	 public void AddAlltocart() throws Exception
	 {
		 sdhome.AddtoCart();
		 Thread.sleep(2000);
	 }
	 
	 }



