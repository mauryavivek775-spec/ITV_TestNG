package district;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DistrictTest  {
	private static WebDriver driver;
	public static SoftAssert softAssert;
	
	
	
	
	@BeforeMethod()
	public static void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.district.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		softAssert = new SoftAssert();
	}
	
	@Test
	public static void selectLocation () {
		//title of the page should be - District by Zomato: Movies, Events, Dining, Sports & Concerts Nearby
		//click on the select location and validate select location text is displayed
		//Enter Mumbai and select Mumbai Validate if Mumbai is selected
		
		String actTitle = driver.getTitle();
		String expTitle = "District by Zomato: Movies, Events, Dining, Sports & Concerts Nearby";
		
		Assert.assertEquals(actTitle, expTitle,"Title is displayed correctly");
		
		WebElement imgLoc = driver.findElement(By.cssSelector("svg[width='32']"));
		
		boolean selectLocVisible = driver.findElement(By.xpath("//h5[text()='Select Location']")).isDisplayed();
		Assert.assertTrue(selectLocVisible,"Select location text is displayed");
		
		
		driver.close();
		

	}

	
}
