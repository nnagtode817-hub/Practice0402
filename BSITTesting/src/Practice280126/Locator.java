package Practice280126;

import org.openqa.selenium.By;

public class Locator {

	
// search bar
	By searchBox = By.name("q");
	
	//submit
	
	By searchButton = By.xpath("//button[@type='submit' ]");
	
	// first product
	
	By firstProduct = By.xpath("//div[text()='ASUS Expertbook P1 Intel Core i3 13th Gen 1315U - (16 GB/512 GB SSD/Windows 11 Home) P1503CVA-S71074WS...']");
	
	//close login popup
	
	//By closePopup = By.xpath("//button[contains(text(),'x')]");
	
	
	
}
