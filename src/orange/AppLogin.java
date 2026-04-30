package orange;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;


public class AppLogin {

	private static WebDriver driver;
	
	@BeforeMethod()
	public static void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Parameters({"username","password"})
	@Test(invocationCount=2)
	public static void loginWithParameter(String uid, String pwd) {
		WebElement edtUsername = (driver.findElement(By.name("username")));
		  WebElement edtPassword = (driver.findElement(By.name("password")));
		  WebElement btnLogin = (driver.findElement(By.cssSelector("[type='submit']")));
		  edtUsername.sendKeys("Admin");
		  edtPassword.sendKeys("admin123");
		  btnLogin.click();
		
	}
	
	@DataProvider(name="LoginData")
	public Object[][] getData() {
		return new Object[][] {
			{"admin123","Aadmin"},
			{"Admin","admin"},
			{"Admin","admin123"},
			{"admin123","admin123"}
		};
	}
	
	@Test(dataProvider="LoginData",dataProviderClass=utils.DataProviderUtils.class,timeOut=1000)
	public static void login(String uid, String pwd) {
		WebElement edtUsername = (driver.findElement(By.name("username")));
	  WebElement edtPassword = (driver.findElement(By.name("password")));
		  WebElement btnLogin = (driver.findElement(By.cssSelector("[type='submit']")));
		  System.out.println("username: "+uid + " password: "+pwd);
		  edtUsername.sendKeys("Admin");
	  edtPassword.sendKeys("admin123");
	  btnLogin.click();
		}
		
	@AfterMethod()
	public static void tearDown() {
}
}