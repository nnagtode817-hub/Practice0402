package Task290126;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonlogin {
	

	public static void main(String[] args) throws IOException {
		
		Reader r = new Reader();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://spcentral.amazon.in/");
		driver.findElement(By.cssSelector("#ap_email")).sendKeys(r.getUsername());
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.findElement(By.cssSelector("#ap_password")).sendKeys((r.getPassword()));
		driver.findElement(By.cssSelector("#auth-signin-button")).click();
		

	}

}
