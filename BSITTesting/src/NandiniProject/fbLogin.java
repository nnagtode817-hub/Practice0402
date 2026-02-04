package NandiniProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class fbLogin {

WebDriver Driver;

public static void main(String[] args) {
				fbLogin obj = new fbLogin();
				obj.L1();

			}
		    public void L1()
		    {
		    Driver = new ChromeDriver();
		    Driver.get("https://www.facebook.com/");
		    
		    
		    
		    
		    
		    
		    
		    // Login page
		    
		    Driver.findElement(By.name("email")).sendKeys("nnagtode817@gmail.com");
		    Driver.findElement(By.name("pass")).sendKeys("Shubhamn@1234");
		    Driver.findElement(By.name("login")).click();
		    
		    
		    }
		

	}


