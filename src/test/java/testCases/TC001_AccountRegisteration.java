package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectModule.AcountLogout;
import pageObjectModule.Dashboard;
import pageObjectModule.HomePage;
import pageObjectModule.RegisterPage;

public class TC001_AccountRegisteration extends BaseClass{

	@Test(groups={"Sanity", "Master"})
	public void AccountRegister()
	{
		try {
			//driver.get("https://tutorialsninja.com/demo/");
		logger.info("***Starting TC001***");
		HomePage h = new HomePage(driver);
		h.ClickMyAccount();
		logger.info("***Clicked MyAccount Button***");
		h.ClickRegister();
		logger.info("***Clicked Register Button***");
		RegisterPage r = new RegisterPage(driver);
		r.FirstName(randomString().toUpperCase());
		r.LastName(randomString().toUpperCase());
		r.Email(randomString()+"@gmail.com");
		r.Telephone(randomNumber());
		
		String password = randomAplhaNumeric();
		
		r.Password(password);
		r.Repassword(password);
		logger.info("***Entered all details***");
		r.checkbox();
		r.submit();
		logger.info("***Clicked Submit***");	
		String Message = r.ConfirmationMsg();
		Assert.assertEquals(Message,"Your Account Has Been Created!");
	 	Dashboard d = new Dashboard(driver);
	 	Thread.sleep(3000);
	 	d.MyAccBtn();
		d.logoutBtn(); 
		AcountLogout al = new AcountLogout(driver);
		al.ClickContinueTo();
		logger.info("***Ended TC001***");
		}
		catch(Exception e) {
			logger.error("Test Failed", e.getMessage());
			logger.debug("Debug logs");
			Assert.fail();;
		}
}
}


