package testCases;

import java.io.File;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.cartPage;
import pageObjects.dashbordpage;
import testBase.BaseClass;

public class TC002_AddtoCartTest extends BaseClass{
	@Test()
	public void verify_AddTocartProduct() throws IOException {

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

			Assert.assertTrue(targetPage);
			File file = captureScreen("verify_login");
	        System.out.println("Screenshot saved: " + file.getAbsolutePath());
	        
	        
	        //Add to Cart 
	        dbp.addItemtoCart();
	        
	        dbp.clickCart();
	        
	        //CartPage
	        cartPage cp =new cartPage(driver);
	        boolean targetPage02 = cp.iscartItempExists();
	        

		} catch (Exception e) {
			// Screenshot on failure
			  File file = captureScreen("verify_login");
		        System.out.println("Screenshot saved: " + file.getAbsolutePath());

		        Assert.fail();

		}
	}
}
