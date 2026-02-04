package Practice020226;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import Practice270126.Locator;

public class Base extends SampleLocator{
	

	WebDriver Driver;

public	Base(String browser)
	{
	Driver = new ChromeDriver();
			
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
	 
	 Driver.get("https://qaplayground.dev/");
	 
	}
}