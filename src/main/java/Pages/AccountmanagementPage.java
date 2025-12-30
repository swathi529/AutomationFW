package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountmanagementPage extends BasePage {
	By homeButton = By.xpath("//div[contains(@class,'opacityOne')]//a[text()='Mobile'and contains(@class,'button')]");
	By plansButton= By.xpath("//button[contains(@aria-controls,'popular-plan-tab')]");
	By selectButton = By.xpath("(//div[@data-plan-price='unlimited-ultimate'])[1]//span[@data-plan-price-value='full']");
    By lineselectionButton = By.xpath("(//div[contains(@class,'is-opened')]//button[contains(@aria-label,'Select line')])[1]");
    By confirmButton = By.xpath("//div[contains(@class,'is-opened')]//button[normalize-space(text())='Confirm']");

    public WebElement homeButtonElement()
	{
		return driver.findElement(homeButton);
	}
    public WebElement plansButtonElement()
  	{
  		return driver.findElement(plansButton);
  	}
    public WebElement selectButtonElement()
  	{
  		return driver.findElement(selectButton);
  	}
    public WebElement lineselectionButtonElement()
  	{
  		return driver.findElement(lineselectionButton);
  	}
    public WebElement confirmButtonElement()
  	{
  		return driver.findElement(confirmButton);
  	}
    
//    public void Accountmanagement() {
//
//        click(homeButton);
//        click(plansButton);
//        click(selectButton);
//        click(lineselectionButton);
//        click(confirmButton);
//    }

    public void Accountmanagement() throws InterruptedException {
    	//getdriver();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.elementToBeClickable(homeButton));
    	homeButtonElement().click();
    	test.info("Clicking on Homepage button");
    	wait.until(ExpectedConditions.elementToBeClickable(plansButton));
    	plansButtonElement().click();
    	test.info("Selectinging Plans");
    	wait.until(ExpectedConditions.elementToBeClickable(selectButton));
    	selectButtonElement().click();
    	test.info("Clicking on select button");
    	wait.until(ExpectedConditions.elementToBeClickable(lineselectionButton));
    	lineselectionButtonElement().click();
    	test.info("Selectinging the line after plan selection");
    	wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
    	confirmButtonElement().click();
    	test.info("Confirming the plan");
    	
    }
    
}
