package basePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagePkg.SdCartpage;
import pagePkg.SdCheckoutPage;
import pagePkg.SdHomePage;
import pagePkg.SdLoginPage;



public class Baseclass {
	
	public static WebDriver driver;
	public static SdLoginPage sdlogin;
	public static SdHomePage sdhome;
	public static SdCartpage sdcart;
	public static SdCheckoutPage sdcheck;
	
	
	
	@BeforeTest
	 
	public void setup() {
		driver =new ChromeDriver();
		 driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
	}
	
	@BeforeMethod
	
	public void aftertest()
	
	{
		sdlogin = new SdLoginPage(driver);
		sdhome= new SdHomePage(driver);
		sdcart = new SdCartpage(driver);
		sdcheck = new SdCheckoutPage(driver);
		
	}

}
