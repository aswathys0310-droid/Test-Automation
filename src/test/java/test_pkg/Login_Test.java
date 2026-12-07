package test_pkg;

import org.testng.annotations.Test;

import basePkg.Base_class;
import page_pkg.Login_page;

public class Login_Test extends Base_class{
	
	@Test
	    public void login() 
	{
	    Login_page usernameobj = new Login_page(driver);
	}
	

}
