package ca.eqbank.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class Hooks {

    static String browserType;
    static String envUrl;

    static {
        Properties prop = new Properties();
        try {
            prop.load(new FileInputStream(new File("config.properties")));
            browserType = prop.getProperty("browser");
            envUrl = prop.getProperty("url");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



//    @BeforeAll// Dont use BeforeAll it wont work
//    public void envSetup() {
//        Properties prop = new Properties();
//        try {
//            prop.load(new FileInputStream(new File("config.properties")));
//            browserType = prop.getProperty("browser");
//            envUrl = prop.getProperty("url");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    @Before
    public void browserSetUp() {


        switch (browserType.toLowerCase()) {
            case "chrome":
              DriverManager.setChromeDriver();
                System.out.println("inside chrome case");
                break;
            case "ie":
                DriverManager.setIeDriver();
                System.out.println("inside Ie case");
                break;
            case "ff":
                DriverManager.setFfDriver();
                System.out.println("inside ff case");
                break;
            case "edge":
//                driver = new FirefoxDriver();
                break;
            default:
                System.out.println("No proper browser selected");
        }
    }

    @After
    public void browserTearDown() {
//      driver.quit();
        System.out.println("-----quitting driver----------");
    }


//    @AfterAll
//    public void afterAllmeth() {
//        System.out.println("inside afterAllmeth");
//    }
}
