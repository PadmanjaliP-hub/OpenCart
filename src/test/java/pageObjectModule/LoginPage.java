package pageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
		super(driver);
		}
	
	@FindBy(id="input-email")
	WebElement Email;
	@FindBy(id="input-password")
	WebElement Password;
	@FindBy(xpath="//a[text()='Forgotten Password']")
	WebElement FP;
	@FindBy(xpath="//input[@value='Login']")
	WebElement LoginButton;
	
	public void mailInput(String EM) {
		Email.sendKeys(EM);
	}
	
	public void passwordInput(String PW) {
		Password.sendKeys(PW);
	}
	
	public void ForgotPassword() {
		FP.click();
	}
	
	public void Login() {
		LoginButton.click();
	}

}
