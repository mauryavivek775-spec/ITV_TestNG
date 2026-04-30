package utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {

	@DataProvider(name="LoginData")
	public Object[][] getData() {
		return new Object[][] {
			
			{"admin123","Aadmin"},
			{"Admin","admin"},
			{"Admin","admin123"},
			{"admin123","admin123"}
		};
	}
	
}
