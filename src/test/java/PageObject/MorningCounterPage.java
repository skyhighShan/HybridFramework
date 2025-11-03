package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class MorningCounterPage extends BasePage{

	public MorningCounterPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@id='generic']")
	WebElement genericentry ;
	
	@FindBy(xpath="//input[@id='item-box']")
	WebElement itemboxentry ;
	
	public void morningcounteraction(String generic,String item ) {
		
		//Assert.assertEquals(driver.getCurrentUrl(), p.getProperty("MorningCounterURL"));
		genericentry.sendKeys(generic);
		itemboxentry.sendKeys(item);
		clearFields();
	}
	
	public void clearFields() {
		genericentry.clear();
		itemboxentry.clear();
	}

}
