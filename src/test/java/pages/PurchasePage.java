package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class PurchasePage {
	WebDriver driver;
	
	public PurchasePage(WebDriver driver) {
		this.driver = driver;}
		By flight = By.xpath(" //td[normalize-space()='United Airlines']/preceding::input[@value='Choose This Flight'] "
			+ "");
	
	public void chooseFlight	() {
		driver.findElement(flight).click();
	}

}
