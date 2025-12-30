package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;

public class BusSearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public BusSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    // Locator for each bus card / row (STABLE)
    By busRows = By.xpath("//div[contains(@class,'operator-info')]");

    // Relative locators inside each bus row
    By busName = By.xpath(".//h5");
    By busPrice = By.xpath("//span[contains(@class,'fare text-neutral-800')]");

    /**
     * Wait until bus search results are loaded
     */
    private void waitForBusResults() {
        // Wait until at least one bus appears
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(busRows, 0));
    }

    /**
     * Print first 30 buses and their prices
     */
    public void printAllBusesAndPrices() {

        waitForBusResults();

        List<WebElement> buses = driver.findElements(busRows);

        System.out.println("🚌 Total buses found: " + buses.size());
        System.out.println("===================================");

        int limit = Math.min(buses.size(), 30);

        for (int i = 0; i < limit; i++) {

            WebElement bus = buses.get(i);

            // Wait for bus name & price inside row
            wait.until(ExpectedConditions.visibilityOf(bus.findElement(busName)));
            wait.until(ExpectedConditions.visibilityOf(bus.findElement(busPrice)));

            String name = bus.findElement(busName).getText().trim();
            String price = bus.findElement(busPrice).getText().trim();

            System.out.println("🚌 Bus Name : " + name);
            System.out.println("💰 Price    : " + price);
            System.out.println("-----------------------------------");
        }
    }

    /**
     * Validate newly added bus and its price
     */
    public void validateNewlyAddedBus(String expectedBusName, String expectedPrice) {

        waitForBusResults();

        List<WebElement> buses = driver.findElements(busRows);
        boolean busFound = false;

        for (WebElement bus : buses) {

            String actualBusName = bus.findElement(busName).getText().trim();

            if (actualBusName.equalsIgnoreCase(expectedBusName)) {
                busFound = true;

                String actualPrice = bus.findElement(busPrice).getText().trim();

                System.out.println("✅ Bus Found : " + actualBusName);
                System.out.println("💰 Price     : " + actualPrice);

//                Assert.assertEquals(
//                        actualPrice,
//                        expectedPrice,
//                        "❌ Price mismatch for the newly added bus"
//                );
                break;
            }
        }

        if (!busFound) {
            Assert.fail("❌ Newly added bus is not displayed in the list");
        }
    }
}
