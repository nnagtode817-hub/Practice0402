package NandiniProject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FbSignUp {

WebDriver Driver;

public static void main(String[] args) {
				FbSignUp obj2 = new FbSignUp();
				obj2.L2();

			}
		    public void L2()
		    {
		    Driver = new ChromeDriver();
		    Driver.get("https://www.facebook.com/");
		    
		    // signUp
		    Driver.findElement(By.xpath("//a[@class=\"_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy\"]")).click();
		    Driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Nandini");
		    Driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Nagtode");
		    Driver.findElement(By.xpath("//select[@7o0-09='birthday_day']")).sendKeys("26");
		    Driver.findElement(By.xpath("//select[@name='birthday_month']")).sendKeys("Jun");
		    Driver.findElement(By.xpath("//select[@name='birthday_year']")).sendKeys("1991");
		    Driver.findElement(By.xpath("//input[@value='1']")).click();
		    Driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("7972299279");
		    Driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Athang@1234");
		    Driver.findElement(By.xpath("//button[@name='websubmit']")).click();

		    
		    
		    
		    
		    
		    
		    }
}
