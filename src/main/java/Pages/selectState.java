package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class selectState extends BasePage {
public void selectStates() {
	 // Navigate to the webpage containing the dropdown
    //driver.get("file:///C:/Users/swath/OneDrive/Desktop/city.html");
    driver.navigate().to("file:///C:/Users/swath/OneDrive/Desktop/city.html");
    // Find the dropdown element by its ID (or any other locator)
    WebElement dropdownElement = driver.findElement(By.id("city"));

    // Create a Select object to interact with the dropdown
    Select dropdown = new Select(dropdownElement);

    // Option 1: Select by visible text
  //  dropdown.selectByVisibleText("Comalapa");

//    // Option 2: Select by value attribute
   //dropdown.selectByValue("Chimaltenango");
//
//    // Option 3: Select by index (0-based)
    dropdown.selectByIndex(6);  // Select the third option

    // Optionally, if you want to check if the dropdown supports multiple selections:
    System.out.println("State");
    
}
public void alertActions() {
	
   driver.navigate().to("file:///C:/Users/swath/OneDrive/Desktop/alert.html");
   
   WebElement alertElement = driver.findElement(By.xpath("//button[@name=\"alertbox\"]"));
   alertElement.click();
 
   Alert alert = driver.switchTo().alert();
   alert.accept();
   WebElement alertElement2 = driver.findElement(By.xpath("//button[@name=\"confirmalertbox\"]"));
   alertElement2.click();
   Alert alert2 = driver.switchTo().alert();
   System.out.println(alert2.getText());
   alert2.dismiss();
   WebElement alertElement3 = driver.findElement(By.xpath("//button[@name=\"promptalertbox1234\"]"));
   alertElement3.click();
   Alert alert3 = driver.switchTo().alert();
   System.out.println(alert3.getText());
   alert3.sendKeys("Yes");
   alert3.accept();
   System.out.println("alerts");
   
}
}

