package by.alfabank.steps;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setUp() {
        Configuration.remote = "http://127.0.0.1:4444/wd/hub";
        Configuration.browser = System.getProperty("browser", "chrome");
        Configuration.browserVersion = System.getProperty("browserVersion", "");
        Configuration.timeout = 20000;
        Configuration.pageLoadTimeout = 40000;
    }
}