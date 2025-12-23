package testPkg;

import org.testng.annotations.Test;

import basePkg.Baseclass;


public class SdLoginTest  extends Baseclass{
	
	@Test
	public void Sdlogintest() throws Exception {


		sdlogin.sendvalues("standard_user", "secret_sauce");
        sdlogin.loginclick();
        Thread.sleep(2000);
    }

}
