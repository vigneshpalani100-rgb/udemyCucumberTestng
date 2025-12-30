package runner;

	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;


	@CucumberOptions(features = "D:\\Selenium\\Eclipse june2025\\selenium practice\\CucumberTestng\\src\\test\\java\\feature\\Orangehrm.feature", 
	glue = "stepdefinition",
	plugin = {
			"pretty", "html:target/cucumber.html" })
	public class Myrunner extends AbstractTestNGCucumberTests{

	
	}

