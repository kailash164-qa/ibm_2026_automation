package runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/googleSearch.feature",
    tags = "@smoke",
    glue = {"stepDefination","hooks"},
    dryRun = false,
    monochrome = true,
    plugin = {"pretty", 
    		"html:target/cucumber-report.html",
    		"json:target/cucumber.json",
    		"junit:target/cucumber.xml",
    		"rerun:target/failed.txt"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
	
	
	@DataProvider(parallel = true)
	public Object[][] scenario() {
		
		return super.scenarios();
	}
	
}