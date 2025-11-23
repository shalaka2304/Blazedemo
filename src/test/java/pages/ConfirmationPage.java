package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage {
	WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
	this.driver = driver;;}
	
	By confirmmsg = By.cssSelector("div[class='container hero-unit'] h1");
	By body = By.cssSelector("tbody");
	
	public String getmsg() {
		return driver.findElement(confirmmsg).getText();
		
	}
	
	public String getbody() {
		return driver.findElement(body).getText();
		
		
	}
	
}
