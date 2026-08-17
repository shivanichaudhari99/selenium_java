package seleniumjava.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import seleniumjava.AbstractComponents.AbstractCompo;

public class CheckoutPage extends AbstractCompo {
	
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy (css =".action__submit")
	WebElement submit;
	
	@FindBy (xpath = "(//button[contains(@class,'ta-item')])[2]")
	WebElement selectItemAsCountry;
	
	
	@FindBy (css ="[placeholder='Select Country']")
	WebElement country;

	
	
	By countryList = By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryname) {
		Actions a = new Actions (driver);
		a.sendKeys(country, countryname).build().perform();
		waitForElementToAppear(countryList);
		selectItemAsCountry.click();
		
	}
	
	public ConfirmationPage submitButton() {
		submit.click();
		ConfirmationPage confirmationpage = new ConfirmationPage(driver);
		return confirmationpage;
		
	}
}
