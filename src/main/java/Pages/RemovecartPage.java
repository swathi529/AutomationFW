package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RemovecartPage extends BasePage {
	 
	By cartButton = By.xpath("//button[@id='gnav20-cart-icon']"); 
	By cartPageLink = By.xpath("//div[@id='gnav20-my-side-nav']//a[text()='Mobile solutions']");
	By deleteCartButton = By.xpath("//button[@class='VDS__MON__icon-button-module__pkRRU  VDS__MON__icon-button-module__V2sdm      VDS__MON__icon-button-module__Jf6jp']");

	public WebElement cartButtonElement() 
	{
		return driver.findElement(cartButton);
	}
	public WebElement cartPageLinkElement() 
	{
		return driver.findElement(cartPageLink);
	}
	public WebElement deleteCartButtonElement() 
	{
		return driver.findElement(deleteCartButton);
	}
	
	public void removeCart() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(cartButton));
		cartButtonElement().click();
		test.info("Clicking on add to cart icon");
		wait.until(ExpectedConditions.elementToBeClickable(cartPageLink));
		cartPageLinkElement().click();
		test.info("Selecting category in cart page");
		wait.until(ExpectedConditions.elementToBeClickable(deleteCartButton));
		deleteCartButtonElement().click();
		test.info("Deleting the item in cart");
	}
	
}
