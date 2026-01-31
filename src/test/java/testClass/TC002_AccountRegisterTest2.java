package testClass;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


import pageObjects.HomePage;
import pageObjects.RegisterPage;

public class TC002_AccountRegisterTest2 extends BaseTest {
		
	@Test
	public void registerUSer() {
		
		try {
			logger.info("****************Starting test case TC001 *****************");
			
			HomePage homePage = new HomePage(driver);
			RegisterPage registerPage = new RegisterPage(driver);
			
			homePage.clickOnRegisterButton();
			registerPage.signupUser();
			String confirmationText = registerPage.verifySuccessfullySingup();
			System.out.println(confirmationText);
			Assert.assertEquals(confirmationText, "ENTER ACCOUNT INFORMATION");
				
		} catch (Exception e) {
			// TODO: handle exception
			logger.error("test failed");
			logger.debug("dbug logs....");
			Assert.fail();
		}
		
		
	}
}
