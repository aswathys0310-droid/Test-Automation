package basePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_pkg.Login_page;

public class Base_class {
	
	public static WebDriver driver; 
    Login_page usernameobj = new Login_page(driver);
	
	
	@BeforeTest
		public void setup()
		{
		    driver = new ChromeDriver();
		    driver.get("https://practicetestautomation.com/practice-test-login/");
			driver.manage().window().maximize();
		}
	
	@BeforeMethod
	public void login_mthd() 
	{
		
	}
}
