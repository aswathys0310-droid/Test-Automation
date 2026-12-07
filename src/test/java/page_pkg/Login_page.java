package page_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"username\"]")WebElement username;
	@FindBy(xpath="//*[@id=\"password\"]")WebElement password;
	@FindBy(xpath="//*[@id=\"submit\"]")WebElement submit_btn;
	
	public Login_page(WebDriver driver) 
	{
        this.driver = driver;
        PageFactory.initElements(driver,this);
	}
        
	 public void login () 
	 {

	        username.sendKeys("student");

	        password.sendKeys("Password123");

	        submit_btn.click();
	 }
}
	

	


