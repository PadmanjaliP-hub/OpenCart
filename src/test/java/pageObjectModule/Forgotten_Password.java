package pageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Forgotten_Password extends BasePage{

	public Forgotten_Password(WebDriver driver) {
		super(driver);
	}

	@FindBy(id="input-email")
	WebElement FP_Email;
	@FindBy(xpath="//input[@value='Continue']")
	WebElement FP_Continue;
	@FindBy(xpath="//div[text()='An email with a confirmation link has been sent your email address.']")
	WebElement FP_ConfirmationMail;

	public void EnterEmail(String Email) {
		FP_Email.sendKeys(Email);
	}

	public void ClickContniue() {
		FP_Continue.click();
	}

	public String ConfirmationMsg() {
		try {
			return(FP_ConfirmationMail.getText());
		}
		catch(Exception e) {
			return(e.getMessage());
		}
	}

}
