package Tests;

import org.testng.annotations.Test;
import Pages.BusSearchPage;

public class BusSearchTest extends BaseTest {

    @Test
    public void verifyNewlyAddedBusAndPrice() {
    	test.info("List of newly added buses and prices");
        BusSearchPage busPage = new BusSearchPage(driver);
        driver.get("https://www.abhibus.com/bus_search/Hyderabad/3/Vijayawada/5/28-12-2025/O");
        // Test data
        String newBusName = "Pramukh Travels";
        String expectedPrice = "₹1599";

        // Print all available buses and prices
        busPage.printAllBusesAndPrices();

        // Validate newly added bus and price
        busPage.validateNewlyAddedBus(newBusName, expectedPrice);
        test.pass("Printed all buses and prices successfully");
    }
}
