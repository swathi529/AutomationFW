package Pages;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.screenshot;

public class LoginPage extends BasePage{
	
	By usernameInput = By.xpath("//input[@class='mvo-input-box']");
	By usernameContinueButton = By.xpath("//button[@class='mvo-main-button am-login-mt-20']");
	By passwordInput = By.xpath("//input[@id='password']");
	By checkboxInput =By.xpath("//input[@id='remember-user-checkbox']");
	By signinButton = By.id("mvo-main-button");
	By continueButton = By.xpath("//button[@class='mvo-main-button am-login-mt-50']");
	By secretqnsInput = By.xpath("//input[@class='mvo-input-box']");
	By secretqnsContinueButton = By.xpath("//button[@class='mvo-main-button am-login-mt-20']");
	
	
	public WebElement usernameInputElement() 
	{
		return driver.findElement(usernameInput);
	}
	public WebElement usernameContinueButtonElement() 
	{
		return driver.findElement(usernameContinueButton);
	}
	public WebElement passwordInputElement() 
	{
		return driver.findElement(passwordInput);
	}
	public WebElement checkboxInputElement() 
	{
		return driver.findElement(checkboxInput);
	}
	public WebElement signinButtonElement() 
	{
		return driver.findElement(signinButton);
	}
	public WebElement continueButtonElement() 
	{
		return driver.findElement(continueButton);
	}
	public WebElement secretqnsInputElement() 
	{
		return driver.findElement(secretqnsInput);
	}
	public WebElement secretqnsContinueButtonElement() 
	{
		return driver.findElement(secretqnsContinueButton);
	}
	/*public void Login(String username, String password, String secqns) {

	    type(usernameInput, username);
	    click(usernameContinueButton);

	    type(passwordInput, password);
	    click(checkboxInput);
	    click(signinButton);

	    click(continueButton);

	    type(secretqnsInput, secqns);
	    click(secretqnsContinueButton);
	}*/
	
	public void Login(String username, String password, String secqns) throws InterruptedException, IOException
	{
		//getdriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		usernameInputElement().sendKeys(username);
		screenshot.takeScreenshot();
		test.info("Entering username");
	    wait.until(ExpectedConditions.elementToBeClickable(usernameContinueButton));
		usernameContinueButtonElement().click();
		test.info("Clicking on username continue button");
		wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        passwordInputElement().sendKeys(password);
        test.info("Entering password");
        checkboxInputElement().click();
        test.info("Confirming the passwordsave button");
		signinButtonElement().click();
		test.info("Clicking on signin button");
		continueButtonElement().click();
		test.info("Clicking on signin continue button");
		wait.until(ExpectedConditions.visibilityOfElementLocated(secretqnsInput));
		secretqnsInputElement().sendKeys(secqns);
		test.info("Answering the secret question");
		secretqnsContinueButtonElement().click();
		test.info("Clicking on continue button");
		
		
	}
	
	/*//xpath
	By usernameinput = By.xpath("//input[@id='ap_email']");
//	By passwordinput = By.xpath("//*[@id=\"pass\"]");
	By signinput = By.className("a-button-input");
	By passwordinput = By.xpath("//input[@class='a-input-text a-span12 auth-autofocus auth-required-field']");
	By Signinpwdinput = By.xpath("//*[@class='a-button a-button-span12 a-button-primary auth-disable-button-on-submit']");
	
	
	//Webelements
	
	
	public WebElement UserNameElement()
	{
		return driver.findElement(usernameinput);
	}
	public WebElement signinputElement()
	{
		return driver.findElement(signinput);
	}
	public WebElement passwordinputElement()
	{
		return driver.findElement(passwordinput);
	}
	public WebElement signinpwdinputElement() 
	{
		return driver.findElement(Signinpwdinput);
	}
	
	//methods

	public void EnterCredentials(String username, String password) throws InterruptedException, IOException
	{
	getdriver();
	Thread.sleep(5000);
	UserNameElement().sendKeys(username);
	screenshot.takeScreenshot();
	signinputElement().click();
	Thread.sleep(7000);
	passwordinputElement().sendKeys(password);
	Thread.sleep(3000);
	signinpwdinputElement().click();
	}*/
}

