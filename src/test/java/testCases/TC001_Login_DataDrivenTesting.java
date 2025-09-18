package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectModule.Dashboard;
import pageObjectModule.HomePage;
import pageObjectModule.LoginPage;
import utilities.Login_DataProvider;

public class TC001_Login_DataDrivenTesting extends BaseClass{

	@Test(dataProvider= "LoginData", dataProviderClass=Login_DataProvider.class)
	public void RunDataDriven(String email, String password, String expected) {
		try {
			HomePage h= new HomePage(driver);
			h.ClickMyAccount();
			logger.info("***Clicked MyAccout Button***");
			h.ClickLogin();
			logger.info("***Clicked Loin Button***");
			LoginPage l= new LoginPage(driver);
			l.mailInput(email);
			l.passwordInput(password);
			logger.info("***Entered all details***");
			l.Login();
			logger.info("***Clicked Login Button***");
			Dashboard d = new Dashboard(driver);
			boolean result = d.VerifyLogin();

			//Data is Valid  >>> Login Success   >>> Test Passed ---- Logout.
			//               >>> Login Unsuccess >>> Test Failed


			//Data is Invalid >>> Login Success   >>> Tested Failed ---- Logout
			//                >>> Login Unsuccess >>> Test Passed

			if (expected.equalsIgnoreCase("Valid")) {
				if(result==true) {
					d.logoutBtn();
					Assert.assertTrue(true);	
				}
				else
				{
					Assert.assertTrue(false);
				}
			}

			if(expected.equalsIgnoreCase("InValid")) {
				if(result==true) {
					d.logoutBtn();
					Assert.assertTrue(false);
				}
				else {

					Assert.assertTrue(true);
				}
			}
		} 
		catch(Exception e){
			Assert.fail();
		}
	}
}

