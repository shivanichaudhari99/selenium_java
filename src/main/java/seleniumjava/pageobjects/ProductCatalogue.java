package seleniumjava.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumjava.AbstractComponents.AbstractCompo;

public class ProductCatalogue extends AbstractCompo{
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		
		//super needs to be done for every child cass 
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	//for driver. we will use page factory whch is webelemet 
	//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	//as it is singular will not use list 
	@FindBy (css = ".ng-animating")
	WebElement spinner;
	
	
	//as method is expectng argment findBy locators BY so we need to pass info in By 
	By productList = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMesage = By.cssSelector("#toast-container");
	
	
	
	public List<WebElement> getProductList() {
		
		//send productList inside it 
		waitForElementToAppear(productList);
		return products;
		
	}
	
	public WebElement getProductByName(String productname) {
		
		//stream will help you to iterate each and every product preset in the list 
		
				//directly giving inside bcoz it ill find inside the product 
				
				//to work on the products just filter out and use it 
				WebElement prod = getProductList().stream()
												.filter(product -> product.findElement(By.cssSelector("b"))
														.getText()
														.equals(productname))
														.findFirst()
														.orElse(null);
				return prod;
		
	}
	
	public void addProductsToCart(String productname) {
		
		
		//
		WebElement prod = getProductByName(productname);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMesage);
		waitForElementToInVisible(spinner);
		
		
		
	}
	
	
	

}
