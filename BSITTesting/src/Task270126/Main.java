package Task270126;

public class Main extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
Main test = new Main();

test.launchBrowser();
test.openUrl();

Module module = new Module(test.driver);
String originalTab = test.driver.getWindowHandle();


// first product search
module.search("Ladies Watches");
Thread.sleep(2000);

module.clickFirstProduct();

// go back
Thread.sleep(3000);
for(String handle : test.driver.getWindowHandles()) {
	if(! handle.equals(originalTab)) {

test.driver.switchTo().window(originalTab);

	}
}


// second product search

module.search("mobiles");
Thread.sleep(2000);
module.clickFirstProduct();

Thread.sleep(3000);
test.closeBrowser();
	}

}
