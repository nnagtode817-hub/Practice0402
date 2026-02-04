package Practice270126;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FBLogin extends Base  {
	
	
	public FBLogin() {
		
		super("chrome");

	
	}
		
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FBLogin FB1= new FBLogin();
		//FB1.login();
		//FB1.createNew();
		
		
		FB1.F3();
   }
	
	 public void login()
	{
		
		Driver.findElement(By.id("email")).sendKeys("balayyababumansion@gmail.com");
		Driver.findElement(By.id("pass")).sendKeys("Ammurio@2023");
		Driver.findElement(By.name("login")).click();
		
	}
	
	/* public void createNew()
	{
		
		Driver.findElement(By.linkText("Create new account")).click();
	}
	
	*/

	public void F3()
	{
		Driver.findElement(newAccount).click();

	}

}