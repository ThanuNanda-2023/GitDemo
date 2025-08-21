package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	public WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		this.driver=driver;
	}
	 By Search=By.xpath("//input[@class='search-keyword']");
	By productName= By.xpath("//h4[@class='product-name']");
	By topDeals=By.xpath("//a[text()='Top Deals']");
	
	public void searchItems(String shortName) {
		driver.findElement(Search).sendKeys(shortName);
	}
	
	public void getSearchText() {
		driver.findElement(Search).getText();

	}
	public String getProductName() {
		return driver.findElement(productName).getText();
	}
	
	public void selectTopDealsPage() {
		driver.findElement(topDeals).click();
	}
}
