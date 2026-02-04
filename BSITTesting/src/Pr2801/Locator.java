package Pr2801;

import org.openqa.selenium.By;

public class Locator {
	// search bar
		
	//By searchBox = By.xpath("//input[@id='twotabsearchtextbox']");
	
	By searchBox = By.xpath("/html/body/div/header/div/div/div[2]/div/form/div[2]/div/input");
		
		//submit
		
		By searchButton = By.xpath("//div[@class='nav-search-submit nav-sprite]");
		
		// first product
		
		By firstProduct = By.xpath("//span[text()='SOFTSPUN Microfiber Cloth - 4 pcs - 40x40 c…']");
		
		
		
	
}
