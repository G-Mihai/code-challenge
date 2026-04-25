import org.junit.platform.suite.api.*;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;

/**
 * Run Cucumber through the JUnit Platform Suite Engine.
 *
 * <p>Surefire does not use JUnits Test Engine discovery functionality and can
 * only discover class based tests.
 */

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinitions")
@ConfigurationParametersResource("cucumber.properties")
public class RunCucumberTest {
}