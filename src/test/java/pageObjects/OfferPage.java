package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OfferPage {
public WebDriver driver;
public String a;
	
By Search=By.xpath("//input[@id='search-field']");
By productName= By.xpath("//td[contains(text(),"+a+")]");
	By TopDeals=By.xpath("//a[text()='Top Deals']");
	
	public OfferPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void topDeals() {
		driver.findElement(TopDeals).click();
	}
	
		
	
	public void searchItems(String shortName) {
		a=shortName;
		driver.findElement(Search).sendKeys(shortName);
	}
	
	public void getSearchText() {
		driver.findElement(Search).getText();

	}
	public String getProductName() {
		return driver.findElement(productName).getText();
		
	}
}
