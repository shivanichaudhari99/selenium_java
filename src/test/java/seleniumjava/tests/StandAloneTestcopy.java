package seleniumjava.tests;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumjava.pageobjects.LoginPage;

public class StandAloneTestcopy {

	public static void main(String[] args) {
		
		
		String productname = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		driver.findElement(By.id("userEmail")).sendKeys("chaudharishivani130@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Shivsep00");
		driver.findElement(By.id("login")).click();
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));  //explicit wait

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));  //css from class use. (mb-3)
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		
		//stream will help you to iterate each and every product preset in the list 
		
		//directly giving inside bcoz it ill find inside the product 
		
		//to work on the products just filter out and use it 
		WebElement prod = products.stream()
										.filter(product -> product.findElement(By.cssSelector("b"))
												.getText()
												.equals(productname))
												.findFirst()
												.orElse(null);
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		
		
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));  //css from id use#   (toast-container)
		
		//css from class use. (ng-animating)
		
		//no nned to give fro driver.  directly you an define locator 
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		//you need to give from driver.
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		//custom css (routerlink="/dashboard/cart")
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		
		//.cartSection h3 - css selector 
		//*[@class='cartSection']/h3 -- xpath 
		
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		
		//if we need to only match we will use anymatch
		Boolean match = cartProducts.stream().anyMatch(cart -> cart.getText().equalsIgnoreCase(productname));
		
		Assert.assertTrue(match);
		
		
		//.className TagName 
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		//xpath - driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");
		//css selector - driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("India");
		
		//we also have action class in java for adv. selenium interactions - we eed to write .build().perform()only it will get life 
		Actions a = new Actions (driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "India").build().perform();
		
		
		//css - .ta-item:nth-of-type(1)
		//dynamic Xpath 
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		String message = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
		
		
	}

}
