package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class dashbordpage extends BasePage{
	
	public dashbordpage(WebDriver driver) {
		super(driver);
	}
	
	//Locations
	@FindBy(xpath="//span[@class='title']") // Dashbord Page heading
		WebElement msgHeading;
	
	//Product
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']")
	WebElement item01;
	
	//cart
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	WebElement btncart;
	
	
	//Actions
		public boolean isDashbordPageExists()
		{
			try
			{
			return (msgHeading.isDisplayed());
			}
			catch(Exception e)
			{
				return false;
			}
		}
		
		public void addItemtoCart() {
			item01.click();
		}
		
		public void clickCart() {
			btncart.click();
		}
		
	
}
