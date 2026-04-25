package stepdefinitions;

import io.cucumber.java.After;
import configuration.DriverConfiguration;

public class Hooks {

    @After
    public void tearDown() {
        new DriverConfiguration().closeDriver();
    }
}
