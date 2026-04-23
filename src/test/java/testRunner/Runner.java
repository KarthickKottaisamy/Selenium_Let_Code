package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
       features = {"src/test/java/features/bookCartLogin.feature"},
        dryRun = false,
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        glue = "stepDefinitions",
        plugin = {"pretty", "html:Cucumberreports"}
)
public class Runner extends AbstractTestNGCucumberTests {

}