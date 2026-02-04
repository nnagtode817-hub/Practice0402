package Practice03022026;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import net.bytebuddy.implementation.bytecode.Throw;



public class sample1 extends BeforeAfter {

	WebDriver driver;
    @Test(priority=1)
	public void method1() throws Exception {
    	try {
    		System.out.println("This is method 1" +1/0);
	    	}
    	catch(Exception e) {
    		System.out.println("Exception");
    		throw  new Exception("")  ;
    	}
	
	}
	@Test(priority=2)
	public void method2() {
		System.out.println("This is method 2");
	
	}
	@Test(priority=0)
	public void method3() {
		System.out.println("This is method 3");
	}
	@Test(priority=3)
	public void method4() {
		System.out.println("This is method 4");
	}
	
	}




