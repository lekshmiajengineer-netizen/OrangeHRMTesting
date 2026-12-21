package test;

import java.io.IOException;

import org.testng.annotations.Test;

import baseorange.BaseClass;
import pages.LeavePage;
import utils.ConfigReader;

public class LeaveTest extends BaseClass {
	@Test
	
	
	public void LogIn() throws IOException
	{
		
		ConfigReader obj1=new ConfigReader();
		LeavePage obj=new LeavePage(driver);
		//obj.logIn("Admin", "admin123");
		obj.logIn(obj1.getProperties("validusername"),obj1.getProperties("validpassword"),obj1.getProperties("fromdatee"),obj1.getProperties("todatee"));
		//String expectedURL="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		//String actualURL=driver.getCurrentUrl();
		//Assert.assertEquals(actualURL, expectedURL);
		
	}
	

}
