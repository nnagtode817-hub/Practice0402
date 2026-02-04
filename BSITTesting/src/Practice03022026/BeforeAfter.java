package Practice03022026;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BeforeAfter {
	@BeforeMethod
	public void method5() {
		System.out.println("This method run before all methods");
	}
	@BeforeClass
	public void method6() {
		System.out.println("Before Class");
	}
	@AfterMethod
	public void method7() {
		System.out.println("AfterMethod");
	}
	@AfterClass
	public void method8() {
		System.out.println("After Class");
	}
}
