package seleniumjava.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import seleniumjava.AbstractComponents.AbstractCompo;

public class cartPage extends AbstractCompo{
	WebDriver driver;
	
	
	@FindBy (css = ".cartSection h3")
	private List<WebElement> cartProductsTitle;
	
	@FindBy (css =".totalRow button")
	WebElement checkOut;
	
	
	//Constructor of class 
	public cartPage(WebDriver driver) {
		
		//super needs to be done for every child cass 
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}


	public Boolean verifyProductDisplay(String productname) {
	
		Boolean match = cartProductsTitle.stream().anyMatch(cart -> cart.getText().equalsIgnoreCase(productname));
	
		return match;
}
	public CheckoutPage goToCheckOut () {
		checkOut.click();
		CheckoutPage checkoutpage = new CheckoutPage(driver);
		return checkoutpage;
		
		
	}

}
