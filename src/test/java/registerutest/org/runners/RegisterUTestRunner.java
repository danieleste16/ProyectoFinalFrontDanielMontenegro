package registerutest.org.runners;


import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
features = "src/test/resources/features",
glue = "registerutest.org.stepDefinitions",
tags = "@RegisterUtest1", plugin = {"pretty"},
snippets = CucumberOptions.SnippetType.CAMELCASE)
public class RegisterUTestRunner {
}
