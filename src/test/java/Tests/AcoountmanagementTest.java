package Tests;

import Pages.AccountmanagementPage;

public class AcoountmanagementTest extends BaseTest{
	public void Accountmanagement() throws InterruptedException {
		//LoginPage login = new LoginPage();
		//login.Login("alladaprem@gmail.com" , "bhadrachalam!123" , "bhadrachalam");	
		AccountmanagementPage account = new AccountmanagementPage();
		account.Accountmanagement();
		test.info("It is in Homepage");
	}
}
