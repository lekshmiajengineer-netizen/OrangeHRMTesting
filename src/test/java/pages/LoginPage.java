package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void logIn(String user,String pass)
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
	}

}
