package Practice020226;
import java.util.HashMap;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class sample extends Base   {
	
	
	public sample() {
		
		super("chrome");
	}
		
	public static void main(String[] args) throws InterruptedException {
		
		sample s1= new sample();
		s1.test();
	}
	
public void test() throws InterruptedException
	{
		
	Driver.findElement(By.xpath("//h3[text()='Verify Your Account']")).click();
	// particular
	Driver.findElement(By.xpath("//input[@class='code']/following-sibling::*")).sendKeys("9");
	//driver.findElement(By.xpath("//input[@class='code']/parent::*")).sendKeys("9");
	Driver.navigate().back();
	
	Thread.sleep(3000);
	
	// input
	
	Driver.get("https://qaplayground.dev/apps/tags-input-box/");
	Driver.findElement(By.xpath("//button[text()='Remove All']")).click();
	Driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Hi Selenium");
	Driver.navigate().back();
	
	//multilevel dropdown
	
	Driver.get("https://qaplayground.dev/apps/multi-level-dropdown/");
	Driver.findElement(By.xpath("//li[contains(@class,'nav-item')]/following-sibling::*/following-sibling::*/following-sibling::*")).click();
	Driver.findElement(By.xpath("//a[text()='My Profile']")).click();
	Driver.navigate().back();
	
	//new tab
	
	Driver.get("https://qaplayground.dev/apps/new-tab/");
	String parentWindow = Driver.getWindowHandle();
	Driver.findElement(By.cssSelector("#open")).click();
	Driver.navigate().back();
	
	//all window
	Set<String> allWindows = Driver.getWindowHandles();
	//for child window
	for (String window : allWindows)  {
		if (!window.equals(parentWindow)) {
			Driver.switchTo().window(window);
		}
	}
      //text on new tab
	
	String text = Driver.findElement(By.tagName("h1")).getText();
	System.out.println(text);
       
	// close child tab
	
	 Driver.close();
	//back to main tab
	Driver.switchTo().window(parentWindow);
	Driver.quit();
	} 
{
	
	//pop up
	
	Driver.get("https://qaplayground.dev/apps/popup/");
	   //parent window
	 String parentWindow = Driver.getWindowHandle();
	   //open button
	Driver.findElement(By.xpath("//a[text()='Open']")).click();
	   //all window handles
	Set<String> allWindows = Driver.getWindowHandles();
	    // child window
	for (String window : allWindows)   {
		if (!window.equals(parentWindow))  {
			Driver.switchTo().window(window);
		}
	}
	     //submit
	Driver.findElement(By.xpath("//button[@type='button']")).click();
	
		// again parent window
	Driver.switchTo().window(parentWindow);
	Driver.navigate().to ("https://qaplayground.dev/apps/context-menu/");
	
	// context menu 

	Actions qa = new Actions(Driver);
	qa.moveToElement(Driver.findElement(By.xpath("/html/body/main/div/p"))).contextClick().build().perform();
	
	//Mouse Hover
	Driver.navigate().to("https://qaplayground.dev/apps/mouse-hover/");
	WebElement moviecard = Driver.findElement(By.xpath("//img[@class='poster']"));
	qa.moveToElement(moviecard).perform();
	
	WebElement buyNow = Driver.findElement(By.xpath("//button[text()='Buy now']"));
	buyNow.click();
	
    // navigation Menu
	Driver.navigate().to("https://qaplayground.dev/apps/links/");
	Driver.findElement(By.xpath("//a[text()='Home']")).click();
	Driver.findElement(By.xpath("//a[text()='About']")).click();
	Driver.quit();

	
	

}       

}

                                         