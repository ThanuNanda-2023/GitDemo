package testNGRunner;
import org.testng.annotations.DataProvider;

//for extent reports we have to add 2 dependency(extent reports aventstack & tech.grasshopper » extentreports-cucumber7-adapter)
//have to create properties files to generate extent report
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//we have to add rerun plugin to run failed scenarios
@CucumberOptions(features="src/test/java/features",
glue="stepDefinition",monochrome=true,plugin= {"html:target/cucumber.html","json:target/cucumber.json",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
		"rerun:target/failed_scenarios.txt"})
public class TestNGRunner extends AbstractTestNGCucumberTests {
	
	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios()
	{
		return super.scenarios();
	}

}

//without using run as TestNG and indirectly running the code with maven command prompt & maven build(run as>>Run configurations>>Maven build>>give project path>enter global as test>click Run button)