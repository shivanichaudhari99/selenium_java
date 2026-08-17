package selenumjava.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumjava.pageobjects.LoginPage;

public class BaseTest {
	
	//we are assigning webdriver variable to the global level so it will have acess to ever where
	public WebDriver driver;
	public LoginPage loginpage;
	
	public WebDriver initializeDriver() throws IOException {
		
		//properties class 
		Properties prop = new Properties();
		
		
		//which will convert the file into input stream -FileInputStream class 
		//it is expectig to send the pah of the file 
		//fis obj will convert the file into input stream obj
		
		//system.setproperty user.dir - it will automatically get the project path
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
															+"\\src\\main\\java\\seleniumjava\\resources\\GlobalData.properties");
		prop.load(fis);
		
		String browserName = prop.getProperty("browser");
		
		
		
		if (browserName.equalsIgnoreCase("chrome"))
		{
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		}
		
		else if (browserName.equalsIgnoreCase("firefox")) {
			//firefox
			
		}
		
		else if (browserName.equalsIgnoreCase("edge")) {
			
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			
		}
		

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
		
		public List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException {
			
			
			//reading (json to string)- we have inbuilt dependencies-FileUtils.
			//and we need to send file as an argument so new file of - 
			
			// .readFileTo String (whole cut ) which means it is getting deprecated boz in the newest method they did is apart from 1st arument when it is trynug to read json file to string it is also asking in what encoding format you are trying to write the string 
			//so that deprecated error will be gone 
			String jsonContent = FileUtils.readFileToString(new File (filePath),StandardCharsets.UTF_8);
			
			
			//String to HashMap - new dependencies called - Jackson Databind - this one of the dependencies which will help to convert json(String Content) to hashmap
			//for convertng we have class called ObjectMapper
			
			ObjectMapper mapper = new ObjectMapper();
			List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
			return data;
			

			
			//data is a list with 2 arguments  {map , map1}
	
	}
		
		public String getScreenshot(String testCaseName) throws IOException {
			
			TakesScreenshot ts = (TakesScreenshot)driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File file = new File(System.getProperty("user.dir") + "//reports" + testCaseName + ".png");
			FileUtils.copyFile(source, file);
			return System.getProperty("user.dir") + "//reports" + testCaseName + ".png";
		}

	
	@BeforeMethod (alwaysRun = true)
		public LoginPage launchApplication() throws IOException 
		{
			
			driver = initializeDriver();
			//create object of the class LoinPage
			//send driver as an argument to the LoginPage class -then all arguments you can catch in the constructor which is written in the LoginPae class 
			loginpage = new LoginPage(driver);
			loginpage.goTo();
			return loginpage;
			
		}
	@AfterMethod (alwaysRun = true)
	public void close() {
		driver.close();
	}
		
	

}
