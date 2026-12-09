package authenticationPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import basePage.basePage;

public class loginPage extends basePage {

	public loginPage(WebDriver driver, WebDriverWait wait) {
		super(driver, wait);
	}

	// locator By
	private By btnLoginHeader = By.id("login2");
	private By txtUsername = By.id("loginusername");
	private By txtPassword = By.id("loginpassword");
	private By btnSubmit = By.cssSelector("button[onclick='logIn()']");
	private By lblWelcome = By.id("nameofuser");

	// method

	public void login(String user, String pass) {
		clickElm(btnLoginHeader);
		setText(txtUsername, user);
		setText(txtPassword, pass);
		clickElm(btnSubmit);
	}

	public String lblWc() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(lblWelcome)).getText().trim();

	}

}
