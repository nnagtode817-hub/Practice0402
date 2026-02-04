package Practice040226;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class TestNG extends TestNG1 {

	WebDriver Driver;
	@Test(priority=2)
	public void read() {
		try {
		System.out.println("this method read the data" + 2/0);
		}
		catch(Exception e) {
			System.out.println("Exception");
		Assert.fail();
		}
	}
    @Test(priority=1)
    public void write() {
    	System.out.println("this method write the data");
    }
    @Test(priority=4)
    public void update() {
    	System.out.println("this method update the data");

    }
    @Test(priority=3)
    public void delete() {
    	System.out.println("this method delete the data");
    }
 
}



