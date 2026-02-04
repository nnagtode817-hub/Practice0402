package Task270126;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	WebDriver driver;
	
	public void launchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	}

	public void openUrl()  {
		driver.get("https://www.flipkart.com/");
	}
    public void closeBrowser() {
    	if (driver != null) {
    		driver.quit();
    }
}
}