package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectModule.AcountLogout;
import pageObjectModule.Dashboard;
import pageObjectModule.HomePage;
import pageObjectModule.LoginPage;

public class TC002_Login extends BaseClass {

	@Test(groups={"Sanity","Master"})
	
	public void AccountLogin() {
		try {
			// driver.get("https://tutorialsninja.com/demo/");
		logger.info("***Starting TC002***");
		HomePage h= new HomePage(driver);
		h.ClickMyAccount();
		logger.info("***Clicked MyAccout Button***");
		h.ClickLogin();
		logger.info("***Clicked Loin Button***");
		LoginPage l= new LoginPage(driver);
		l.mailInput(p.getProperty("email"));
		l.passwordInput(p.getProperty("password"));
		logger.info("***Entered all details***");
		l.Login();
		logger.info("***Clicked Login Button***");
		Dashboard d = new Dashboard(driver);
	 	Thread.sleep(3000);
	 	d.MyAccBtn();
		d.logoutBtn(); 
		AcountLogout al = new AcountLogout(driver);
		al.ClickContinueTo();
		logger.info("***Ended Tc002***");
	}
		catch(Exception e) {
			logger.error("Test Failed", e.getMessage());
			logger.debug("Debug logs");
			Assert.fail();
		}
	}

}
