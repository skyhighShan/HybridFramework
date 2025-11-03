package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class HomePage  extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
	
	@FindBy(xpath="//span[text()='Dispensary']")
	WebElement Dispensary;
	
	@FindBy(xpath="//a[@href='#/Dispensary']//span[contains(@class,'ad-sign')]")
	WebElement dispensaryToggle;
	
	@FindBy(xpath="//*[@id=\"Dispensary\"]/li[2]/a/span[1]")
	WebElement sale;
	
	@FindBy(xpath="/html/body/my-app/div/div/div[3]/div[2]/div/div/app-activate-dispensary/div/div/div[2]/div/div[1]/a/div/span[2]/i[1]")
	WebElement MainDispensary;
	
	@FindBy(xpath="(//span[text()='click to Activate'])[1]")
	WebElement MorningCounter;
	
	public void HomePageActivities() {
		Assert.assertEquals(driver.getTitle(),"DanpheHealth");
		Assert.assertEquals(true,Dispensary.isDisplayed());
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dispensaryToggle);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", dispensaryToggle);
		boolean salebtn=sale.isDisplayed();
		Assert.assertEquals(salebtn,sale.isDisplayed());
		MainDispensary.click();
		MorningCounter.click();
		
		
		
	}
	
	
	
	

}
