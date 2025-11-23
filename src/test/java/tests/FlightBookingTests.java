package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.ConfirmationPage;
import pages.HomePage;
import pages.PurchasePage;
import pages.ReservePage;

public class FlightBookingTests extends BaseTest {
	
	@Test
	public void bookFlightTest() {
		HomePage home = new HomePage(driver);
			home.selectDepartureCity("Boston");
			home.selectDestinationCity("London");
			home.clickButton();
	}

	@Test (dependsOnMethods = {"bookFlightTest"})
	
	public void purchasePageTest() {
		
		PurchasePage purchase = new PurchasePage(driver); 
			purchase.chooseFlight();
		
		
	}
	@Test (dependsOnMethods = {"purchasePageTest"})
	
	public void reserveBookingTest() {
		
		ReservePage reserve = new ReservePage(driver);
		 	reserve.name1("Shalaka");
			reserve.address1("Dubai Silicon Oasis");
			reserve.city1("Dubai");
			reserve.state1("UAE");
			reserve.zipCode1("000000");
			reserve.cityCard("American Express");
			reserve.creditCardNumber1("450 5645 569875");
			reserve.creditCardMonth1("March");
			reserve.creditCardYear1("2026");
			reserve.nameOnCard1("Shalaka Gaikwad");
			reserve.rememberMe1();
			reserve.purchaseFlightButton1();
		
		
	}
	@Test (dependsOnMethods = {"reserveBookingTest"})

	public void confirmationPageTests () {
		ConfirmationPage confirm = new ConfirmationPage(driver);
			confirm.getmsg();
			confirm.getbody();
}

	

}
