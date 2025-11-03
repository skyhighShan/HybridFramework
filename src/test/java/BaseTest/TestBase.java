package BaseTest;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class TestBase {
	public WebDriver driver;
	public Properties p;

	@BeforeClass
	@Parameters({ "browser" })
	public void setup(String br) throws IOException {

		FileReader fr = new FileReader(
				"C:\\Users\\skyhi\\eclipse-workspace\\HybridFramework1\\src\\test\\resources\\config.properties");
		p = new Properties();
		p.load(fr);

		if (p.getProperty("ExecutionType").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			switch (br.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			default:
				System.out.println("No matching browser");
				return;
			}

			driver = new RemoteWebDriver(new URL("http://192.168.29.191:4444/wd/hub"), capabilities);
		}

		if (p.getProperty("ExecutionType").equalsIgnoreCase("local")) {

			switch (br) {
			case "Chrome":
				driver = new ChromeDriver();
				break;
			case "Firefox":
				driver = new FirefoxDriver();
				break;
			}
		}

		driver.get(p.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterClass
	public void close1() {
		// driver.close();
	}

}
