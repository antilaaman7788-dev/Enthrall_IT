package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//*[contains (text(), 'Login/Signup')]") // linktext
	WebElement loginSignup;

	@FindBy(xpath = "//input[@id='id_username']") // id
	WebElement userid;

	@FindBy(xpath = "//input[@id='password']") // id
	WebElement password;

	@FindBy(xpath = "//button[@id='loginBtn']") // xpath
	WebElement loginbtn;

	public void loginWeb() throws InterruptedException {

		loginSignup.click();
		Thread.sleep(3000);
		userid.sendKeys("Antilaaman7788@gmail.com");
		Thread.sleep(3000);
		password.sendKeys("Mizi564");
		Thread.sleep(3000);
		loginbtn.click();

	}

}
