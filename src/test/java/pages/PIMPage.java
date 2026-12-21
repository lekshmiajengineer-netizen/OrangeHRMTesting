package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PIMPage {
	
WebDriver driver;
	
	public PIMPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void logIn(String user,String pass,String firstname,String lastname,String idnum)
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
		
		WebElement pim=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a"));
		pim.click();
		
		WebElement add=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button"));
		add.click();
		
		WebElement name=driver.findElement(By.name("firstName"));
		name.sendKeys(firstname);
		
		WebElement last=driver.findElement(By.name("lastName"));
		last.sendKeys(lastname);
		
		WebElement id=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input"));
		id.sendKeys(idnum);
		
		WebElement save=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]"));
		save.click();

}
	
}
