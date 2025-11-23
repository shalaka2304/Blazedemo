package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	
	WebDriver driver;


	public HomePage (WebDriver driver) {
		this.driver = driver;	}
	
	By departureDropdown = By.name("fromPort");
	By destinationDropdown = By.name("toPort");
	By findFlightsButton = By.xpath("//input[@value='Find Flights']");
	
	public void selectDepartureCity (String city) {
		driver.findElement(departureDropdown).sendKeys(city);
	}
	
	public void selectDestinationCity(String dcity) {
		driver.findElement(destinationDropdown).sendKeys(dcity);
	}
	
	public void clickButton() {
		driver.findElement(findFlightsButton).click();
	}
}
