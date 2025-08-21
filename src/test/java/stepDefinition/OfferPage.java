package stepDefinition;





import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import utils.TestContextSetup;

public class OfferPage{
public WebDriver driver;
public String Product;
pageObjects.OfferPage offerPage;
//String[] Item;
//To use same driver in 2 step definitions we have to do dependency injection(picocontainer),Spring Framework EJB	
//we have to create constructor & calls those driver & product variable using textcontextsetup
TestContextSetup tcs;
public OfferPage(TestContextSetup tcs) {
	this.tcs=tcs;
	offerPage=tcs.POM.getOfferPage();
}

@Then("User searched for same shortname {string} in offers page to check if product exists")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exists(String shortName) {
		offerPage.topDeals();
		tcs.GU.SwitchToChildWindow();
		offerPage.searchItems(shortName);
		Assert.assertTrue(offerPage.getProductName().contains(shortName));
	
		//System.out.println(Product);
		//tcs.driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys(tcs.Product);
		//Boolean a=tcs.driver.findElement(By.xpath("//td[contains(text(),"+tcs.Product+")]")).isDisplayed();
		//if(a) {
			//System.out.println("Short name exists in offer page");
		//}
		
		
	}

}
