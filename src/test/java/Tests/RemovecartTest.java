package Tests;


import java.io.IOException;

import Pages.HomePage;
import Pages.RemovecartPage;

public class RemovecartTest extends BaseTest{
	public void removeCart() throws InterruptedException, IOException {
		HomePage actions = new HomePage();
		actions.Homepageshop();
		RemovecartPage removeitem = new RemovecartPage();
		removeitem.removeCart();
	}
}
