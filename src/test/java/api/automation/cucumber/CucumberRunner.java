package api.automation.cucumber;


import api.automation.testbase.TestBase;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;


@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/feature/",
        tags = "@smoke"

)
public class CucumberRunner extends TestBase {

}
