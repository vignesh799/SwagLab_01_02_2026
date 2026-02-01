package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class cartPage extends BasePage {
	public cartPage(WebDriver driver) {
		super(driver);
	}

	// Locations
	@FindBy(xpath="//div[@class='inventory_item_name']")
	WebElement msgcartadd;

	

	// Actions
	public boolean iscartItempExists() {
		try {
			return (msgcartadd.isDisplayed());
		} catch (Exception e) {
			return false;
		}
	}

	
}
