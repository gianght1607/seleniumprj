package basePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class basePage {
	protected WebDriver driver;
	protected WebDriverWait wait;
	public basePage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	public void clickElm(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}
	
	public void setText(By locator, String str) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(str);
	}
	
	public void getText(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}
	public String getTextAlert() {
		return wait.until(ExpectedConditions.alertIsPresent()).getText().trim();
	}
	
	

}
