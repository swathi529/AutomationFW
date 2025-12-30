package Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Pages.HomePage;
import Pages.selectState;
import utils.ConfigReader;
import utils.datepicker;

public class HomeTest extends BaseTest {
	
	@Test
	public void Homepageshop() throws InterruptedException, IOException {
	//	LoginPage login = new LoginPage();
	//	login.Login("alladaprem@gmail.com" , "bhadrachalam!123" , "bhadrachalam");
		test.info("User is on Home page");
		HomePage actions = new HomePage();
		test.pass("Home page shop action completed successfully");

		actions.Homepageshop();
}
	@Test
public void selectTest() {
	test.info("Selecting state from dropdown");
	selectState st= new selectState();
	st.selectStates();
	test.pass("State selected successfully");
}
	@Test
	public void alertTest() {
		test.info("Handling alert popup");
		selectState alerts = new selectState();
		alerts.alertActions();
		test.pass("Alert handled successfully");
	}
	@Test
	public void calenderTest() throws InterruptedException {
		test.info("Navigating to calendar page");
		driver.get("https://www.abhibus.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		 test.info("Selecting journey dates");
		datepicker dp = new datepicker();
		
	        // Wait for the specific eleme nt to be visible before performing the actions
	        WebElement datePickerElement1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Onward Journey Date']")));  // Modify XPath according to your calendar element
	        datePickerElement1.click();
	        dp.selectDate("15", "December", "2025");
	        
	        
	        dp.selectDate("16", "December", "2025");
	        
	        
	        dp.selectDate("17", "December", "2025");

	        test.pass("Calendar date selected successfully");
	}
	@Test
	
	public void Test2() {
		ConfigReader cr = new ConfigReader();
		System.out.println(cr.getProperty("username"));
		
	}
}

	