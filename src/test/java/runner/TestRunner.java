package runner;

import org.junit.platform.suite.api.*;
import static io.cucumber.junit.platform.engine.Constants.*;


@Suite
@SelectClasspathResource("FeatureFiles")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinitions,Base")
@ConfigurationParameter(
	    key = io.cucumber.junit.platform.engine.Constants.EXECUTION_DRY_RUN_PROPERTY_NAME,
	    value = "false"
	    )
@ConfigurationParameter(
		key = "cucumber.filter.tags",
		value = "@test")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
value = "pretty,com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:,rerun:target/failed.txt")


public class TestRunner {

}
