package pageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage{

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="input-firstname")
	WebElement FirstName;
	@FindBy(id="input-lastname")
	WebElement LastName;
	@FindBy(id="input-email")
	WebElement Email;
	@FindBy(id="input-telephone")
	WebElement Telephone;
	@FindBy(id="input-password")
	WebElement Password;
	@FindBy(id="input-confirm")
	WebElement Repassword;
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement PrivacyPolicy;
	@FindBy(xpath="//input[@value='Continue']")
	WebElement Continue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;

	//private WebElement msConfirmation;


	public void FirstName(String FN){
		FirstName.sendKeys(FN);
	}
	public void LastName(String LN) {
		LastName.sendKeys(LN);
	}
	public void Email(String EM) {
		Email.sendKeys(EM);
	}
	public void Telephone(String Number) {
		Telephone.sendKeys(Number);
	}
	public void Password(String Pass) {
		Password.sendKeys(Pass);
	}
	public void Repassword(String Repass) {
		Repassword.sendKeys(Repass);
	}
	public void checkbox() {
		PrivacyPolicy.click();
	}
	public void submit() {
		Continue.click();
	}

	public String ConfirmationMsg() {
		try {
			return (msgConfirmation.getText());
		}
		catch(Exception e){
			return (e.getMessage());
		}
	}
}

