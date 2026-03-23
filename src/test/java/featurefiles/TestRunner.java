package featurefiles;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(features="src/test/java/featurefiles",glue="practice.stepDefition",
monochrome=true,plugin="html:reports/cucumber.html",tags="@Regression")
public class TestRunner extends AbstractTestNGCucumberTests{

}
