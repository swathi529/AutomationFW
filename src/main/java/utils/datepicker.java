package utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Pages.BasePage;

public class datepicker extends BasePage{

    public void selectDate(String targetDay, String targetMonth, String targetYear) throws InterruptedException {
    //	JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
    	//jsExecutor.executeScript("window.open('https://www.abhibus.com/', '_blank');");
    	driver.switchTo().newWindow(WindowType.TAB);
    	driver.get("https://www.abhibus.com/");
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	 Set<String> windowHandles = driver.getWindowHandles();

         // Convert the Set to an array
         String[] handles = windowHandles.toArray(new String[0]);

         // Switch to the new window (second handle in the array)
         driver.switchTo().window(handles[handles.length-1]);
        Thread.sleep(4000);
     
         WebElement iframe = null;
         boolean isIframePresent = false;
         try {
        	  iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='wiz-iframe-intent']")));
             isIframePresent = true; // If no exception is thrown, iframe is present
         } catch (Exception e) {
             isIframePresent = false; // If the iframe is not found, set it to false
         }

         if (isIframePresent) {
             // If iframe is present, switch to iframe and close it
             driver.switchTo().frame(iframe);
             wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='closeButton']"))).click();
             driver.switchTo().defaultContent();
             System.out.println("Iframe found and closed.");
         } else {
             // If iframe is not present, skip iframe interaction
             System.out.println("Iframe not found. Skipping iframe interaction.");
         }
//         if(driver.findElement(By.xpath("//iframe[@id='wiz-iframe-intent']")).size() > 0) {
//         iframe = driver.findElement(By.xpath("//iframe[@id='wiz-iframe-intent']"));
//         driver.switchTo().frame(iframe);
//        driver.findElement(By.xpath("//button[@id='closeButton']")).click();
//        driver.switchTo().defaultContent();
//         }else {
//        	 System.out.println("Iframe not found. Skipping iframe interaction.");
//         }
//         Set<String> windowHandlesAfter = driver.getWindowHandles();
//         windowHandlesAfter.removeAll(handles);
//         String newTabHandle = windowHandlesAfter.iterator().next();
//         driver.switchTo().window(newTabHandle);

    	 
        // Click on the date picker field to open the calendar
         WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Onward Journey Date']")));
         dateField.click();

        // Navigate and select the target date dynamically
        boolean isDateSelected = false;

        while (!isDateSelected) {
            // Get the current month and year from the calendar header
          //  WebElement monthYearHeader = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']"));
          //  String displayedMonthYear = monthYearHeader.getText();  // Example: "November 2025"

          //  String[] monthYearParts = displayedMonthYear.split(" ");
        
            String currentMonth =driver.findElement(By.xpath("//div[@class='container month light neutral text ']//div[@class=' col']/span[1]")).getText();
            String currentYear = driver.findElement(By.xpath("//div[@class='container month light neutral text ']//div[@class=' col']/span[2]")).getText();

            System.out.println("Currently displayed month/year: " + currentMonth + " " + currentYear);

            // Compare current month/year with the target
            if (currentMonth.equals(targetMonth) && currentYear.equals(targetYear)) {
                // If the desired month and year are displayed, select the date
                WebElement date = driver.findElement(By.xpath("//a[text()='" + targetDay + "']"));
                
                date.click();
                isDateSelected = true;  // Exit loop once the date is selected
            } else {
                // If the current month is before the target month, click "Next" button
                WebElement nextButton = driver.findElement(By.xpath("//span[@class=\"calender-month-change\"]"));
                nextButton.click();
                // Wait for the next month's calendar to load
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='ui-datepicker']")));

            }
        }
       // System.out.println("date");
        driver.switchTo().window(handles[0]);
    }        
}
