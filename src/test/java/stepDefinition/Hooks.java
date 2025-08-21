package stepDefinition;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContextSetup;

public class Hooks {
	public TestContextSetup tcs;
	
	
	public Hooks(TestContextSetup tcs) {
		this.tcs=tcs;
	
	}
	@After
	public void AfterScenario() throws IOException {
	tcs.TB.DriverInvoke().quit();
		//driver=tcs.TB.DriverInvoke();
		//driver.quit();
	}
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException {
		WebDriver driver=tcs.TB.DriverInvoke();
		if(scenario.isFailed()) {
			//we have to cast driver to TakesScreenshot and have to call method
			File SourcePath=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			//to convert file into byte format we have to add dependency(Apache Commons IO)
			byte[] fileContent=FileUtils.readFileToByteArray(SourcePath);
			//Attach to extent report
			scenario.attach(fileContent,"image/png", "imageName");
	}
	}

}
