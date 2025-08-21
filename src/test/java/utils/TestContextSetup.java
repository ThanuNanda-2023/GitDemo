package utils;


import java.io.IOException;


import org.openqa.selenium.WebDriver;


import pageObjects.PageObjectManager;

public class TestContextSetup {
	public WebDriver driver;
		public PageObjectManager POM;
		public TestBase TB;
		public String Product;
		public GenericUtils GU;
	
	public TestContextSetup() throws IOException {
		TB=new TestBase();
		POM=new PageObjectManager(TB.DriverInvoke());//calling driver from test base class method(driver invoke) using testbase obj
		GU=new GenericUtils(TB.DriverInvoke());
	}
	
	
}
