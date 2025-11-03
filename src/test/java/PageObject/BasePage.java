package PageObject;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
	
	WebDriver driver;
	Properties p;
	
	public BasePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void fileload() throws IOException {
		FileReader fr = new FileReader("C:\\Users\\skyhi\\eclipse-workspace\\HybridFramework1\\src\\test\\resources\\config.properties");
		p=new Properties();
		p.load(fr);
	}

}
