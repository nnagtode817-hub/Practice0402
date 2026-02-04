package Practice040226;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;

public class TestNG1  {
     @AfterClass
	public void fetch() {
		System.out.println("this method fetch the data");
	}
     @BeforeMethod
    public void retrieve() {
    	System.out.println("this method retrieve the data");
    }







}
