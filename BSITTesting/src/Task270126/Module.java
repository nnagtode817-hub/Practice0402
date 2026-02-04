package Task270126;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Module {
WebDriver driver;
WebDriverWait wait;


// constructor
public Module(WebDriver driver) {
	this.driver = driver;
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}
//1.
public void search(String product) {
	
	try {
		WebElement close = 
	wait.until(ExpectedConditions.elementToBeClickable(Locator.closePopup));
	close.click();
	} catch (Exception e)   {
		System.out.println("No popUp appeared");	
	}
	
	//2.
	
	WebElement search = 
	wait.until(ExpectedConditions.visibilityOfElementLocated(Locator.searchBox));
	search.clear();
	search.sendKeys(product);
	
	//3.
	
	WebElement btn = driver.findElement(Locator.searchButton);
	((JavascriptExecutor)driver).executeScript("arguments[0].click();", btn);
}
public void clickFirstProduct() {
	WebElement product =
	wait.until(ExpectedConditions.elementToBeClickable(Locator.firstProduct));
	product.click();
    


}
}