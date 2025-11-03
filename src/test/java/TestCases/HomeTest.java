package TestCases;

import org.testng.annotations.Test;

import BaseTest.TestBase;
import PageObject.HomePage;

public class HomeTest extends TestBase{
	
	HomePage hp = new HomePage(driver);
	@Test(priority=2)
	public void VerifyHomeTest() {
		
		hp.HomePageActivities();
		
	}

}
