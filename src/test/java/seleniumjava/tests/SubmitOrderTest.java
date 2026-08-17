package seleniumjava.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumjava.pageobjects.CheckoutPage;
import seleniumjava.pageobjects.ConfirmationPage;
import seleniumjava.pageobjects.LoginPage;
import seleniumjava.pageobjects.ProductCatalogue;
import seleniumjava.pageobjects.cartPage;
import seleniumjava.pageobjects.orderPage;
import selenumjava.TestComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {

	//String productname = "ZARA COAT 3";
	//String countryname = "India";
	

	
	//we dont require static void main we will use testng annotations, so that we can run method without using public static void main 
	//it will convert to testng
	@Test (dataProvider = "getData", groups = {"purchase"})
	

	//public void submitOrder (String email, String Password, String productname)
	public void submitOrder (HashMap<String, String> input) throws IOException{
		
		
		
		ProductCatalogue productCatalogue = loginpage.loginApplication(input.get("email"), input.get("password"));
		

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductsToCart(input.get("productname"));
		cartPage cartpage = productCatalogue.clickOnCart();
	
		//as it returns true or false that's why boolean 
		Boolean match = cartpage.verifyProductDisplay(input.get("productname"));
		
		//validation cannot go in page object files that's why will user here  on match 
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.goToCheckOut();
		
		checkoutpage.selectCountry("India");
		ConfirmationPage confirmtionPage = checkoutpage.submitButton();
		
		String confirmationpage = confirmtionPage.getConfirmationMessage();
		
		//assertion should be inside your test not in page object  
		Assert.assertTrue(confirmationpage.equalsIgnoreCase("Thankyou for the order."));
		
		
	}
	
	
	//to verify zaracoat is displayed in orders page 
	
	@Test (dependsOnMethods = {"submitOrder"})
	public void orderHistory() {
		
		ProductCatalogue productCatalogue = loginpage.loginApplication("chaudharishivani130@gmail.com", "Shivsep00");
		orderPage orderpage = productCatalogue.clickOnOrder();
		Assert.assertTrue(orderpage.verifyOrderDisplay("ZARA COAT 3"));
		
	}
	

	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\seleniumjava\\data\\PurchaseOrder.json");
		return new Object [] [] {{data.get(0)}, {data.get(1)}};

	}
}

//		@DataProvider
//		public Object[][] getData() {
//		return new Object [] [] {{"chaudharishivani130@gmail.com" , "Shivsep00" , "ZARA COAT 3" , "India" },{"ajinkya1@gmail.com" , "Ajinkya@00" , "ADIDAS ORIGINAL" , "India"}};
//		}
		
		
//		hash map for directly giving key value pair
//		
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "chaudharishivani130@gmail.com");
//		map.put("password", "Shivsep00");
//		map.put("productname", "ZARA COAT 3");
//		
//
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map.put("email", "ajinkya1@gmail.com");
//		map.put("password", "Ajinkya@00");
//		map.put("productname", "ADIDAS ORIGINAL");
//		
//		
//		return new Object [] [] {{map},{map1}};
		
		
		
