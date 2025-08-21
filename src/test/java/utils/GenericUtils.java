package utils;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class GenericUtils {

	public WebDriver driver;
	public GenericUtils(WebDriver driver) {
		this.driver=driver;
	}
	
	public void SwitchToChildWindow() {
	Set<String> S=driver.getWindowHandles();
	Iterator<String> I=S.iterator();
	String parentWindow=I.next();
	String childWindow=I.next();
	driver.switchTo().window(childWindow);
	}
}
