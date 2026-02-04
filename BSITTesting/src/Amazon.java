import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	WebDriver driver;
	
	
	public void f1() {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
	}

	public static void main(String[] args) {
	Amazon amazon = new Amazon();	 
     amazon.f1();
	}

}
