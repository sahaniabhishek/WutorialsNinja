package testCases;


import org.testng.annotations.Test;

import pageObjects.LoginAccount;
import pageObjects.MyAccount;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {
	@Test
	public void verify_Login() {
		logger.info("**** Starting the TC001_LoginTest *******");
		
		try {
			MyAccount ma = new MyAccount(driver);
			ma.clickMyAccount();
			logger.info("Clicked on MyAccount link..");
			ma.ClickLogin();
			logger.info("Clicked on Login link..");
			
			LoginAccount la = new LoginAccount(driver);
			logger.info("Providing customer details...");
			la.clickEmail(p.getProperty("email"));
			la.clickPassword(p.getProperty("password"));
			logger.info("**** Ending the TC001_LoginTest *******");
			
		}
		catch(Exception e) {
			logger.error("Test Failed");
		}
		
	}

	
	

}
