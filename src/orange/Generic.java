package orange;

import org.testng.annotations.*;

public class Generic {

	@BeforeSuite
	public static void beforeSuite() {
		System.out.println("Before suite");
	}
	
	@AfterSuite
	public static void afterSuite() {
		System.out.println("After suite");
	}
}
