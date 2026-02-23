package com.devsu.runners;

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.ConfigurationParameter;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("/features/flujoCompra.feature")
@ConfigurationParameter(
    key = PLUGIN_PROPERTY_NAME, 
    value = "pretty,net.serenitybdd.cucumber.core.plugin.SerenityReporterParallel,timeline:build/test-results/timeline")
@ConfigurationParameter(key = "cucumber.glue", value = "com.devsu.stepdefinitions")

public class TestsRunnerFlujoCompra {
     
}
