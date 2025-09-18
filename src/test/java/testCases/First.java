package testCases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class First {
	@Test
	public void runprogram() {

		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://music.amazon.com/");
		WebElement search = driver.findElement(By.id("navbarSearchInput"));
		search.click();
		search.sendKeys("Hello");
		//WebElement searchicon = driver.findElement(By.xpath("//button[@name='search"));
		WebElement searchicon = driver.findElement(By.id("navbarSearchInputButton"));
		searchicon.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement song = wait.until(ExpectedConditions.elementToBeClickable(
				
				By.xpath("//a[normalize-space(text())='Hello'] | //div[@title='Hello']")));

		song.click();



		//WebElement a = driver.findElement(By.xpath("//div[text()='Hello']/following-sibling::button[contains(@class,'play')]"));
		//div[text()='Hello'] |	//div[@title='Hello']
		//a.click();
		//int count = a.size();
		//for (int i=0; i<count; i++) {
		//String FirstHello1 = a.get(i).getText();
		//}
	}
}