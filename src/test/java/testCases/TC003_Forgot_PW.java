package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectModule.Forgotten_Password;
import pageObjectModule.HomePage;
import pageObjectModule.LoginPage;

public class TC003_Forgot_PW extends BaseClass{
	@Test(groups={"Sanity", "Regression", "Master"})
	public void ForgotPW() {
		try {
			// driver.get("https://tutorialsninja.com/demo/");
		logger.info("***Started TC003***");
		HomePage h = new HomePage(driver);
		h.ClickMyAccount();
		logger.info("***Clicked MyAccount Button***");
		h.ClickLogin();
		logger.info("***Cicked Login Button***");
		LoginPage l = new LoginPage(driver);
		l.ForgotPassword();
		Forgotten_Password fp = new Forgotten_Password(driver);
		fp.EnterEmail("padmanjalipari1@gmail.com");
		logger.info("***Entered all details***");
		fp.ClickContniue();
		logger.info("***Clicked Submit***");
		String Message_FP = fp.ConfirmationMsg();
		Assert.assertEquals(Message_FP,"An email with a confirmation link has been sent your email address.");
		logger.info("***Ended TC003***");
		}
		catch(Exception e)
		{
			logger.error("Test failed");
			logger.debug("Debug logs");
		}
	}
}
