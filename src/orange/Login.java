package orange;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Login {
	public static WebDriver driver;

	@BeforeClass
	public static void beforeClass() {
		System.out.println("Before class");
		//creating an object of Selenium driver
	      driver = new ChromeDriver();
	      System.setProperty("webdriver.chrome.driver", "C:\\Users\\Vivek\\Software\\Chrome Driver-146\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	}
	
	@BeforeMethod
	public static void beforemethod() {
		System.out.println("Before method");
		 //Maximize the browser window
		  driver.manage().window().maximize();
		  
		// launch the chrome browser and navigate to the application
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	@Test(priority=1,groups= {"smoke","regression"}) //
	public static void login() {
		System.out.println("Executing login test case");
	}
	
	@Test(priority=3,groups="sanity") //
	public static void setLocation() {
		System.out.println("Executing setLocation test case");
	}
	
	@Test(priority=3,groups="smoke") //
	public static void searchMovie() {
		System.out.println("Executing searchMovie test case");
	}
	
	@Test(priority=3,groups="sanity",dependsOnMethods="login") //
	public static void logout() {
		System.out.println("Executing logout test case");
	}
	
//	@AfterMethod
//	public static void afteremethod() {
//		System.out.println("After method");
//	}
//	
	@AfterClass
	public static void afterClass() {
		System.out.println("After class");
	}
	
	
	
}
