package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseorange.BaseClass;

import pages.PIMPage;
import utils.ConfigReader;

public class PIMTest extends BaseClass{
	
@Test

	
	public void validLogIn() throws IOException
	{
		
		ConfigReader obj1=new ConfigReader();
		PIMPage obj=new PIMPage(driver);
		//obj.logIn("Admin", "admin123");
		obj.logIn(obj1.getProperties("validusername"),obj1.getProperties("validpassword"),obj1.getProperties("firstnamee"),obj1.getProperties("lastnamee"),obj1.getProperties("idnumber"));
		
	}

}
