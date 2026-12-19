package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseorange.BaseClass;
import pages.LoginPage;
import utils.ConfigReader;

public class LogInTest extends BaseClass{
	

	@Test(priority=1)
	
	public void validLogIn() throws IOException
	{
		
		ConfigReader obj1=new ConfigReader();
		LoginPage obj=new LoginPage(driver);
		//obj.logIn("Admin", "admin123");
		obj.logIn(obj1.getProperties("validusername"),obj1.getProperties("validpassword"));
		String expectedURL="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		String actualURL=driver.getCurrentUrl();
		Assert.assertEquals(actualURL, expectedURL);
		
	}
	
	@Test(priority=2)
	
	public void invalidLogIn() throws IOException
	{
		ConfigReader obj1=new ConfigReader();
		LoginPage obj=new LoginPage(driver);
		obj.logIn(obj1.getProperties("invalidusername"),obj1.getProperties("invalidpassword"));
		boolean status=driver.getCurrentUrl().contains("auth/login");
		Assert.assertTrue(status);
		
	}
	
@Test(priority=3)
	
	public void validUsername() throws IOException
	{
	ConfigReader obj1=new ConfigReader();
	    LoginPage obj=new LoginPage(driver);
		obj.logIn(obj1.getProperties("validusername2"),obj1.getProperties("invalidpassword2"));
		boolean status=driver.getCurrentUrl().contains("auth/login");
		Assert.assertTrue(status);
		
	}

@Test(priority=4)

public void validPassword() throws IOException
{
	ConfigReader obj1=new ConfigReader();
	LoginPage obj=new LoginPage(driver);
	obj.logIn(obj1.getProperties("invalidusername2"),obj1.getProperties("validpassword2"));
	boolean status=driver.getCurrentUrl().contains("auth/login");
	Assert.assertTrue(status);
	
}

@Test(priority=5)

public void emptyUsername() throws IOException
{
	ConfigReader obj1=new ConfigReader();
	LoginPage obj=new LoginPage(driver);
	obj.logIn(obj1.getProperties("emptyusername"),obj1.getProperties("validpassword3"));
	boolean status=driver.getCurrentUrl().contains("auth/login");
	Assert.assertTrue(status);
	
}

@Test(priority=6)

public void emptyPassword() throws IOException
{
	ConfigReader obj1=new ConfigReader();
	LoginPage obj=new LoginPage(driver);
	obj.logIn(obj1.getProperties("validusername3"),obj1.getProperties("emptypassword"));
	boolean status=driver.getCurrentUrl().contains("auth/login");
	Assert.assertTrue(status);
	
	
}

@Test(priority=7)

public void bothEmpty() throws IOException
{
	ConfigReader obj1=new ConfigReader();
	LoginPage obj=new LoginPage(driver);
	obj.logIn(obj1.getProperties("emptyusername2"),obj1.getProperties("emptypassword2"));
	boolean status=driver.getCurrentUrl().contains("auth/login");
	Assert.assertTrue(status);
	
}







}
