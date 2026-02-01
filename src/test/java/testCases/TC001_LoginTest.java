package testCases;

import java.io.File;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.dashbordpage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {

	@Test()
	public void verify_login() throws IOException {

		try {

			// Login
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
//			lp.setEmail("standard_user");
//			lp.setPassword("secret_sauce");
			Thread.sleep(3000);
			lp.clickLogin();

			// Dashboard
			dashbordpage dbp = new dashbordpage(driver);
			boolean targetPage = dbp.isDashbordPageExists();
			
//			dbp.addItemtoCart();
			
			Assert.assertTrue(targetPage);
			File file = captureScreen("verify_login");
	        System.out.println("Screenshot saved: " + file.getAbsolutePath());

		} catch (Exception e) {
			// Screenshot on failure
			  File file = captureScreen("verify_login");
		        System.out.println("Screenshot saved: " + file.getAbsolutePath());

		        Assert.fail();

		}
	}

}
