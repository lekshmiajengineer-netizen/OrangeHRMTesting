package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LeavePage {
	
WebDriver driver;
	
	public LeavePage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	public void logIn(String user,String pass,String fromdate,String todate)
	{
		WebElement username=driver.findElement(By.name("username"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//WebElement username1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		username.sendKeys(user);
		WebElement password=driver.findElement(By.name("password"));
		//WebElement pass1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
		password.sendKeys(pass);
		
		WebElement submit=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		//WebElement submit=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")));
		submit.click();
		
		WebElement leave=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[3]/a"));
		leave.click();
		
		WebElement apply=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[1]/a"));
		apply.click();
		
		WebElement dropdown = wait.until( ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'oxd-select-text-input')]")));
		dropdown.click();

			// Select US - Bereavement
		WebElement leaveType = wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//span[normalize-space()='US - Bereavement']")));
		leaveType.click();
		
		// From Date
		WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//form/div[2]/div/div[1]//input")));
		from.click();
		from.sendKeys(fromdate);
		from.sendKeys(Keys.ENTER);

		// To Date
		WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form/div[2]/div/div[2]//input")));
		to.click();
		to.sendKeys(todate);
		to.sendKeys(Keys.ENTER);
		
		WebElement save=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[4]/button"));
		save.click();
		
		
		
		
		
	}

}
