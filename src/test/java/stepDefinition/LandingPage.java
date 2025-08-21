package stepDefinition;

//driver.manage().timeouts().implicityWait(Duration.ofSeconds(3));

//import org.testng.Assert;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utils.TestContextSetup;


public class LandingPage {
public WebDriver driver;
//public String Product;
pageObjects.LandingPage landingPage; //page objects
//String[] Item;
//pageObjects.LandingPage lp=new pageObjects.LandingPage();
TestContextSetup tcs;
public LandingPage(TestContextSetup tcs) {
	this.tcs=tcs;
	this.landingPage=tcs.POM.getLandingPage();//automatically invoke driver bcz of constructor
}


	@Given("User is on GreenCart Landing part")
	public void user_is_on_green_cart_landing_part() throws IOException {
		
		//Assert.assertTrue(landingPage.getProductName().contains("Tom"));
		
		}
	
	@When("User searched with shortname {string} and extracted actual name of product")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
	   // tcs.driver.findElement(lp.Search).sendKeys(shortName);
	    //driver.findElement(By.xpath("//button[@class='search-button']")).click();
	   // Product= driver.findElement(By.xpath("//h4[@class='product-name']")).getText();
	    //Item=Product.split(" ");
		landingPage.searchItems(shortName);
	    Thread.sleep(3000);
	    tcs.Product= landingPage.getProductName().split("-")[0].trim();
	    System.out.println(tcs.Product);
	}
	
	
	
}
