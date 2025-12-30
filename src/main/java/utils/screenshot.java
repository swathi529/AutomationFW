package utils;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.text.SimpleDateFormat;

import org.openqa.selenium.TakesScreenshot;

import com.google.common.io.Files;

import org.openqa.selenium.OutputType;

import Pages.BasePage;

public class screenshot extends BasePage {
	public static void takeScreenshot() throws IOException {
        // Take the screenshot
        File screenshott = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()); 
        File screenshot = new File("screenshots");
        File destination = new File(screenshot, "screenshot_" + timestamp + ".png");
        // Copy the screenshot to the desired location
        Files.copy(screenshott, destination);

       
    }
}
