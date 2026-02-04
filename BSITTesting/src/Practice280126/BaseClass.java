package Practice280126;



	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.bidi.module.Browser;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;

	public class BaseClass extends Locator{
		

		WebDriver driver;

	public	BaseClass(String browser)
		{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
				 
		driver.get("https://www.flipkart.com/");
		 
		}

		
		
	}
