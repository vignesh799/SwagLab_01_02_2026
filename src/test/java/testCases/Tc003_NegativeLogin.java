package testCases;

import java.io.File;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class Tc003_NegativeLogin extends BaseClass{
	@Test()
	public void Tc003_NegativeLogin() throws IOException {

		try {

			// Login
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(p.getProperty("nemail"));
			lp.setPassword(p.getProperty("npassword"));
			Thread.sleep(3000);
			lp.clickLogin();

		

		} catch (Exception e) {
			// Screenshot on failure
			  File file = captureScreen("verify_login");
		        System.out.println("Screenshot saved: " + file.getAbsolutePath());

		        Assert.fail();

		}
	}

}
