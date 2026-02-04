package Task270126;

import org.openqa.selenium.By;

public class Locator {
    public static By closePopup = By.xpath("//span[@class='_30XB9F']");
    public static By searchBox = By.name("q");
	 public static By searchButton = By.xpath("//button[@type='submit']");
     public static By firstProduct = By.xpath("//div[contains(@class,'_1AtVbE')]//a[1]");
}
