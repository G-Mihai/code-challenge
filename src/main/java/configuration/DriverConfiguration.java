package configuration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.io.*;
import java.time.Duration;
import java.util.Properties;

public class DriverConfiguration {

    private Properties properties;
    public static WebDriver driver;

    public DriverConfiguration() {
        properties = new Properties();
        try {
            InputStream input = getClass().getResourceAsStream("/config/config.properties"); // Adjust to match actual classpath location
            if (input == null) {
                throw new FileNotFoundException("Config file not found in classpath: /config/config.properties");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config properties: " + e.getMessage(), e); // Better error handling
        }
    }

    public String getBrowserType() {
        return properties.getProperty("browserType");
    }

    public String googleHomepage() {
        return properties.getProperty("googleHomepage");
    }

    public WebDriver getDriver(){
        if (driver == null) {
            driver = getObject();
        }
        return driver;
    }

    public void closeDriver(){
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public WebDriver getObject() {
        switch (getBrowserType()) {
            case "firefox":
                System.out.println("Opening firefox driver");
                driver = new FirefoxDriver();
                break;
            case "chrome":
                System.out.println("Opening chrome driver");
                driver = new ChromeDriver();
                break;
            default:
                driver = new ChromeDriver();
                break;
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        return driver;
    }
}
