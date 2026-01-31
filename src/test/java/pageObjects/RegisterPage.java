package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage{
		
	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@data-qa='signup-name' and @name='name']")
	WebElement username;
	
	@FindBy(xpath = "//input[@data-qa='signup-email' and @name='email']")
	WebElement email;
	
	@FindBy(xpath = "//button[text()='Signup']")
	WebElement signUpButton;

	@FindBy(xpath = "(//h2[@class=\"title text-center\"]/b)[1]")
	WebElement confirmationText;
	
	public void signupUser() {
		username.sendKeys("Radhika123");
		email.sendKeys("rad123@gmail.com");
		signUpButton.click();
	}
	
	public String verifySuccessfullySingup() {
		try {
			return (confirmationText.getText());
		} catch (Exception e) {
			// TODO: handle exception
			return (e.getMessage());
		}
	}
	
	
	
}
