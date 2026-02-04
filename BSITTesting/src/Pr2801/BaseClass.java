package Pr2801;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass extends Locator {
	

	WebDriver Driver;

public	BaseClass(String browser)
	{
	//Driver = new ChromeDriver();
			
	 switch (browser) {
	case "chrome" : 
	
		Driver = new ChromeDriver();
		break;
	
	case "firefox" : 
		
		Driver = new FirefoxDriver();
		break;
	
	default:
		throw new IllegalArgumentException("No such browser: " + browser);
	}
	 
	 Driver.get("https://www.amazon.in/");
	 
	}

	
	
}
