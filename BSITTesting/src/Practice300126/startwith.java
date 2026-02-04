package Practice300126;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import NandiniProject.fbLogin;

public class startwith {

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
		    Driver.findElement(By.xpath("//form[starts-with(@id,'u_0_6_/X')]"));
		    
		    Driver.findElement(By.xpath("//input[contains(@name, 'email')]")).sendKeys("nnagtode817@gmail.com");
		    Driver.findElement (By.xpath("//input[contains(@placeholder,'Password')]")).sendKeys("Shubhamn@1234");
		    Driver.findElement(By.name("login")).click();
		    
		    
		    }
		

	}


