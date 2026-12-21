package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class AdminPage {
	
WebDriver driver;
	
	public AdminPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void logIn(String user,String pass,String user1,String pass1,String conf,String hint)
	{
		WebElement username=driver.findElement(By.name("username"));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//WebElement username1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		username.sendKeys(user);
		WebElement password=driver.findElement(By.name("password"));
		//WebElement pass1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
		password.sendKeys(pass);
		
		WebElement submit=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		//WebElement submit=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")));
		submit.click();
		
		WebElement admin=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span"));
		admin.click();
		
		WebElement add=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button"));
		add.click();
		
		
		// Click User Role dropdown
		WebElement dropdown = driver.findElement(By.xpath("//form/div[1]/div/div[1]/div/div[2]/div/div"));
		dropdown.click();

		// Select Admin
		WebElement adminclick = driver.findElement(By.xpath( "//div[contains(@class,'oxd-select-option')]//span[text()='Admin']"));
		adminclick.click();
		
		WebElement dropdown1 = driver.findElement(By.xpath("//form/div[1]/div/div[3]/div/div[2]/div/div"));
		dropdown1.click();
			
			// Select Enabled
		WebElement enabled = driver.findElement(By.xpath("//div[contains(@class,'oxd-select-option')]//span[text()='Enabled']"));
		enabled.click();	
		
		WebElement username2=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input"));
		username2.sendKeys(user1);
		
		WebElement password2=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/input"));
		password2.sendKeys(pass1);
		
		WebElement confirm=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div[2]/input"));
		confirm.sendKeys(conf);
		
		WebElement hintname=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[2]/div/div[2]/div/div/input"));
		hintname.sendKeys(hint);
		
		WebElement save=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]"));
		save.click();
		
	}


}
