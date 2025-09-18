package pageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Dashboard extends BasePage{

	public Dashboard(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//span[text()='My Account']")
	WebElement MyAccount;
	@FindBy(xpath="//a[text()='Logout']")
	WebElement logout;
    @FindBy(xpath="//h2[text()='My Account']")
    WebElement loginMsg;
	public void MyAccBtn() {
		MyAccount.click();
	}


	public void logoutBtn() {
		logout.click();
	}
	
	
	public boolean VerifyLogin() {
		try {
		return loginMsg.isDisplayed();
		}
		catch (Exception e){
			return false;

		}
		
		
	}
}
