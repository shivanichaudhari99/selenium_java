package seleniumjava.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumjava.AbstractComponents.AbstractCompo;

public class orderPage extends AbstractCompo{
	WebDriver driver;
	
	@FindBy (css = "tr td:nth-child(3)")
	private List<WebElement> orderProducts;
	
	@FindBy (css =".totalRow button")
	WebElement checkOut;

	public orderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean verifyOrderDisplay(String productname) {
		
		Boolean match = orderProducts.stream().anyMatch(order -> order.getText().equalsIgnoreCase(productname));
		return match;
}

}
