package Tests;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;



import Pages.LoginPage;

public class LoginTest extends BaseTest{
	@Test
public void LoginWithMail() throws InterruptedException, IOException {
	LoginPage login = new LoginPage();
	login.Login("alladaprem@gmail.com" , "bhadrachalam!123" , "bhadrachalam");
}
	@Test
    public void validLogin() {
        Assert.assertTrue(true);
    }

    @Test
    public void invalidLogin() {
        Assert.fail();
    }
/*	public void Homepageshop() throws InterruptedException {
	LoginPage login = new LoginPage();
	login.Login("alladaprem@gmail.com" , "bhadrachalam!123" , "bhadrachalam");	
	HomePage actions = new HomePage();
	actions.Homepageshop();
}*/

	/*public void Accountmanagement() throws InterruptedException {
		//LoginPage login = new LoginPage();
		//login.Login("alladaprem@gmail.com" , "bhadrachalam!123" , "bhadrachalam");	
		AccountmanagementPage account = new AccountmanagementPage();
		account.Accountmanagement();
	}*/

}

