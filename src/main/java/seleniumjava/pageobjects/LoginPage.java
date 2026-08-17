package seleniumjava.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumjava.AbstractComponents.AbstractCompo;

public class LoginPage extends AbstractCompo{
	
	
	//local object 
	WebDriver driver;
	
	//constructor - same name as class name 
	//initialize the cod - will happen first at the beginning of the code in the class
	//this. - refers to current class instance variable which is (WebDriver (driver)) -- refers to the local class only 
	
	//same argument you need to define here also 
	public LoginPage(WebDriver driver) {
		
		//page object have knowledge about driver that we are getting it from test files 
		//and abstract is parent so we are extending it from parent 
		//from child to parent you can send variables(driver) by super
		//from parent to catch the driver you need to declare constructor 
		
		
		super(driver);
		//initialization
		this.driver = driver;	
		
		//method called init elements which will have to write first, which will take care  of constructing that using driver argument what you send in the method 
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//PageFactory -- yo can reduce the syntax of your WebElement 
	@FindBy(id = "userEmail")
	WebElement userEmails;
	
	@FindBy(id = "userPassword")
	WebElement userPasswords;
	
	@FindBy(id = "login")
	WebElement submitLogin;
	
	@FindBy (css= "[class*='flyInOut']")
	WebElement errorMessage;
	
	
	public ProductCatalogue loginApplication (String email, String password ) {
		userEmails.sendKeys(email);
		userPasswords.sendKeys(password);
		submitLogin.click();
		ProductCatalogue productCatalogue = new ProductCatalogue (driver);
		return productCatalogue;
	}
	
	public String getErrorMessage () {
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo () {
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
}
