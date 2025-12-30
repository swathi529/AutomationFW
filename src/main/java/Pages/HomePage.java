package Pages;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.screenshot;

public class HomePage extends BasePage{

	By shopButton = By.xpath("//button[@id='gnav20-Shop-L1']");
	By devicesButton = By.xpath("//a[@id='gnav20-Shop-L2-2']");
	By smartphonesButton = By.xpath("//a[@id='gnav20-Shop-L3-1']");
	By selectphoneButton = By.xpath("//span[text()='Apple iPhone 17 Pro']");
	By addtocartButton = By.xpath("//button[@aria-label='Add to cart']");
	
	
	public WebElement shopButtonElement()
	{
		return driver.findElement(shopButton);
	}
	public WebElement devicesButtonElement()
	{
		return driver.findElement(devicesButton);
	}

	public WebElement smartphonesButtonElement()
	{
		return driver.findElement(smartphonesButton);
	}

	public WebElement selectphoneButtonElement()
	
	{
		return driver.findElement(selectphoneButton);
	}
	public WebElement addtocartButtonElement()
	{
		return driver.findElement(addtocartButton);
	}

	public void Homepageshop() throws InterruptedException, IOException
	{
		//getdriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(shopButton));
		shopButtonElement().click();
		test.info("Clicking on shop link");
		wait.until(ExpectedConditions.elementToBeClickable(devicesButton));
		devicesButtonElement().click();
		test.info("Clicking on Devices Button");
		wait.until(ExpectedConditions.elementToBeClickable(smartphonesButton));
		smartphonesButtonElement().click();
		test.info("Clicking smart phones button");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", selectphoneButton);
		wait.until(ExpectedConditions.elementToBeClickable(selectphoneButton));
		selectphoneButtonElement().click();
		test.info("Selectinging smart phones button");
		wait.until(ExpectedConditions.elementToBeClickable(addtocartButton));
		addtocartButtonElement().click();
		screenshot.takeScreenshot();
		test.info("Smart phone added to cart");
		
	}
	
}
