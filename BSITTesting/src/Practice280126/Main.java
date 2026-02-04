
package Practice280126;

public class Main extends BaseClass {
	
	
	//constructor
	public Main() {
	
	super("chrome");
	}
	
	
	//first method with class name Locator
	public void searchLaptop() throws InterruptedException {
		//close popup
		//driver.findElement(closePopup).click();
		
		
		// search laptop
		
		driver.findElement(searchBox).sendKeys("laptop");
		driver.findElement(searchButton).click();
		Thread.sleep(3000);
		
		// click 1st laptop
		try {
		driver.findElement(firstProduct).click();
		Thread.sleep(3000);
		}catch (Exception e) {
		System.out.println("Please check product name");
		}
	}
	
	
	
	public static void main(String[] args) throws InterruptedException {
		Main m = new Main();
		m.searchLaptop();
	

	}

}
