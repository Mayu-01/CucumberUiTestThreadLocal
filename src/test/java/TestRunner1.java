import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(
        features="src/test/resources/features/Login.feature",
//        features={"[CUCABLE:FEATURE]"},
        glue={"ca.eqbank.stepdefs"},
        plugin = {
                "pretty", "html:target/cucumber-reports.html"
//                "json:target/cucumber-report/[CUCABLE:RUNNER].json"
        }
)
public class TestRunner1 {
}
