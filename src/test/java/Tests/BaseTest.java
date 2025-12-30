package Tests;

import java.lang.reflect.Method;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;



import Pages.BasePage;


public class BaseTest extends BasePage {
	
	 @BeforeSuite
	    public void setupReport() {
	    beforeTest();
	    }
	   

    @BeforeMethod
    public void setup(Method method) throws InterruptedException {
    	test = extent.createTest(method.getName(),"Executing test case: " + method.getName());
        getdriver();
//        LoginPage login = new LoginPage();
//        login.Login("alladaprem@gmail.com", "bhadrachalam!123", "bhadrachalam");
//        test.info("Navigated to Verizon");

    }

    @AfterMethod
    public void tear() {
        driver.quit();
    }
    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        extent.flush(); // Finalizes the report
    }
}
