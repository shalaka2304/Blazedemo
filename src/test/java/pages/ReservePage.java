package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ReservePage {
	
	WebDriver driver;
	
	public ReservePage(WebDriver driver){
	this.driver = driver;}
	
	By name = By.xpath("//input[@id='inputName']");
	By address = By.xpath ("//input[@id='address']");
	By city = By.xpath ("//input[@id='city']");
	By state = By.xpath ("//input[@id='state']");
	By zipCode = By.xpath ("//input[@id='zipCode']");
	By cardType = By.xpath ("//select[@id='cardType']");
	By creditCardNumber = By.xpath ("//input[@id='creditCardNumber']");
	By creditCardMonth = By.xpath ("//input[@id='creditCardMonth']");
	By creditCardYear = By.xpath ("//input[@id='creditCardYear']");
	By nameOnCard = By.xpath ("//input[@id='nameOnCard']");
	By rememberMe = By.xpath ("//input[@id='rememberMe']");
	By purchaseFlightButton = By.xpath ("//input[@value='Purchase Flight']");

	public void name1(String name1) {
		driver.findElement(name).sendKeys(name1);
	}
	
	public void address1(String address1) {
		driver.findElement(address).sendKeys(address1);
	}
	
	public void city1(String city1) {
		driver.findElement(city).sendKeys(city1);
	}
	
	public void state1(String state1) {
		driver.findElement(state).sendKeys(state1);
	}
	public void zipCode1(String zipCode1) {
		driver.findElement(zipCode).sendKeys(zipCode1);
	}
	public void cityCard(String cardType1) {
		Select select = new Select (driver.findElement(cardType));
		select.selectByVisibleText(cardType1);
		}
	public void creditCardNumber1(String creditCardNumber1) {
		driver.findElement(creditCardNumber).sendKeys(creditCardNumber1);
	}
	public void creditCardMonth1(String creditCardMonth1) {
		driver.findElement(creditCardMonth).sendKeys(creditCardMonth1);
	}
	public void creditCardYear1(String creditCardYear1) {
		driver.findElement(creditCardYear).sendKeys(creditCardYear1);
	}
	public void nameOnCard1(String nameOnCard1) {
		driver.findElement(nameOnCard).sendKeys(nameOnCard1);
	}
	public void rememberMe1() {
		driver.findElement(rememberMe).click();
	}
	public void purchaseFlightButton1() {
		driver.findElement(purchaseFlightButton).click();
	}
	


}

