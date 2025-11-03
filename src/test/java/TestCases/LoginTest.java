package TestCases;

import org.testng.annotations.Test;

import BaseTest.TestBase;
import PageObject.HomePage;
import PageObject.MorningCounterPage;
import PageObject.loginPage;
import Utilities.Dataprovider_1;

@Test
public class LoginTest extends TestBase {

	@Test//(dataProvider = "dp", dataProviderClass =Dataprovider_1.class)
	public void verifyLogin() {

		loginPage lp = new loginPage(driver);
		HomePage hp = new HomePage(driver);
		MorningCounterPage mp = new MorningCounterPage(driver);
		
		lp.enterlogin("admin", "pass123");
		hp.HomePageActivities();
		mp.morningcounteraction("Tablet", "tablet");
		
	}

}
