package seleniumjava.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import selenumjava.TestComponents.BaseTest;

public class NegativeTest extends BaseTest{
	@Test (groups = {"ErrorHandling"})
	public void loginErrorValidation () throws IOException{
		

		loginpage.loginApplication("chaudharishivani130@gmail.com", "Shiv00");
		Assert.assertEquals("Incorrect email or password.", loginpage.getErrorMessage());

}
}