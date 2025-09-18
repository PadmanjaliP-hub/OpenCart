package pageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AcountLogout extends BasePage{

	public AcountLogout(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//a[text()='Continue']")
	WebElement ContinueToHomePage;
	
	public void ClickContinueTo() {
		ContinueToHomePage.click();
	}

}
