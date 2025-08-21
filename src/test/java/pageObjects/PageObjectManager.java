package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
public WebDriver driver;
LandingPage landingPage;
OfferPage offerPage;

	public PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}

	public LandingPage getLandingPage() {
		landingPage=new LandingPage(driver); //pageobject landingpage class
		return landingPage;
	}
	
	public OfferPage getOfferPage() {
		offerPage=new OfferPage(driver); //pageobject landingpage class
		return offerPage;
	}
}
