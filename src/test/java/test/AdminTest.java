package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseorange.BaseClass;
import pages.AdminPage;
import utils.ConfigReader;

public class AdminTest extends BaseClass {
	
	
@Test(priority=1)
	
	public void LogIn() throws IOException
	{
		
		ConfigReader obj1=new ConfigReader();
		AdminPage obj=new AdminPage(driver);
		//obj.logIn("Admin", "admin123");
		obj.logIn(obj1.getProperties("validusername"),obj1.getProperties("validpassword"),obj1.getProperties("addusername"),obj1.getProperties("addpassword"),obj1.getProperties("confirmpass"),obj1.getProperties("hintidea"));
		//String expectedURL="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		//String actualURL=driver.getCurrentUrl();
		//Assert.assertEquals(actualURL, expectedURL);
		
	}
	

}
