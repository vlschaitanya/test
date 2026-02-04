package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@SuppressWarnings("deprecation")
	@RunWith(Cucumber.class)
	@CucumberOptions(
			features = "src/test/resources/Feature/languageSelection.feature",
			glue={"runner"},monochrome=true,
			plugin={"pretty","html:target/HtmlReports.html",
					"json:target//JSONReports.xml"}
			)
public class TestRunner extends AbstractTestNGCucumberTests {

}
