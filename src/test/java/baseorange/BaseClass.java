package baseorange;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public class BaseClass {
	
	public static WebDriver driver;
	@BeforeMethod
	
	public void setUp() throws IOException
	{
		ConfigReader obj=new ConfigReader();		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
	driver.get(obj.getProperties("url"));
		
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	/*fterMethod
	
	public void tearDown()
	{
		driver.quit();
	
	}*/
	

}
