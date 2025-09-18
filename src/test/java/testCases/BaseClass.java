package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass{

	public WebDriver driver;
	public Logger logger;
	public Properties p;

	@BeforeMethod(groups= {"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void beforeclass(String os, String br) throws IOException {

		FileInputStream fis = new FileInputStream("./src/test/resources/config.properties");
		p=new Properties();
		p.load(fis);

		logger=LogManager.getLogger(this.getClass());

		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {

			DesiredCapabilities cap = new DesiredCapabilities();

			cap.setPlatform(Platform.WIN10);
			cap.setBrowserName("Chrome");
			//os

			if(os.equalsIgnoreCase("Windows")) {
				cap.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("mac")) {
				cap.setPlatform(Platform.MAC);
			}
			else {
				System.out.println("No browser matching");
				return;
			}

			//browser
			switch(br.toLowerCase()) 
			{
			case "chrome" : cap.setBrowserName("chrome");
			break;
			case "edge" : cap.setBrowserName("MicrosoftEdge");
			break;
			default : System.out.println("No matching browser");
			return;
			}
			driver = new RemoteWebDriver(new URL("http://192.168.1.37:4444/wd/hub"), cap);

		}

		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch (br.toLowerCase()) {
			case "chrome":driver = new ChromeDriver();
			break;
			case "edge" : driver = new EdgeDriver();
			break;
			case "firefox" : driver = new FirefoxDriver();
			break;
			default: System.out.println("Invalid browser name..");
			return;
			}
		}

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
	}

	public String randomString() {
		String generateString = RandomStringUtils.randomAlphabetic(5);
		return generateString;	
	}

	public String randomNumber() {
		String generateNumber = RandomStringUtils.randomNumeric(10);
		return generateNumber;	
	}

	public String randomAplhaNumeric() {
		String generateString = RandomStringUtils.randomAlphabetic(3);
		String generateNumber = RandomStringUtils.randomNumeric(3);
		return (generateString+"@"+generateNumber);	
	}

	@AfterMethod(groups= {"Sanity","Regression","Master"})
	public void afterclass() {
		driver.quit();
	}

}
