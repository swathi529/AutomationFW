package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class BasePage {

    public static WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;
	    public void beforeTest() {
	        // Setting the file path for the report
	        ExtentSparkReporter htmlReporter = new ExtentSparkReporter("extent-report.html");
	        extent = new ExtentReports();
	        extent.attachReporter(htmlReporter);
	    }

    public void getdriver() {
      
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://secure.verizon.com/signin");
      
    }
}
