package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchmobilePage extends BasePage {

	By searchButton = By.xpath("//button[@id='gnav20-search-icon']");
	By searchTextInput = By.xpath("//input[@name='q']");
	
	public WebElement searchButtonElement() 
	{
		return driver.findElement(searchButton);
	}
	public WebElement searchTextInputElement() 
	{
		return driver.findElement(searchTextInput);
	}
	public void searchMobile() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(searchButton));
		searchButtonElement().click();
		test.info("Clicking on serach button");
		//Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchTextInput));
		searchTextInputElement().sendKeys("iphone 15 pro max");
		test.info("Sending the product name for searhing ");
		
	}
}
