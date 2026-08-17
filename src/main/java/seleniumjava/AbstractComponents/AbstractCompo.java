package seleniumjava.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumjava.pageobjects.cartPage;
import seleniumjava.pageobjects.orderPage;

public class AbstractCompo {
	
	//again create local obj
	 WebDriver driver;
	 

	public AbstractCompo(WebDriver driver) {
		
		//from parent to catch the driver you need to declare constructor 
		//give life to driver by this by taking it from the page obj 	
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (css = "[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy (css = "[routerlink*='myorders']")
	WebElement orderHeader;
	
	public void waitForElementToAppear (By findBy) {
		
		//webelement will start with driver and only locator with By is called as By Locator
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));  //explicit wait
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));  //css from class use. (mb-3)
	}
	
	public void waitForWebElementToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));  
		wait.until(ExpectedConditions.visibilityOf(findBy));
		
	}
	
	public cartPage clickOnCart() {
		
		cartHeader.click();
		cartPage cartpage = new cartPage(driver);
		return cartpage;
	
	}

	public orderPage clickOnOrder() {
		orderHeader.click();
		orderPage orderpage = new orderPage(driver);
		return orderpage;
		
	}
	
	public void waitForElementToInVisible (WebElement ele) {
		
		
		//here it was starting by driver i.e is WebElement thats why giving Webelement ele
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); 
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}


}
