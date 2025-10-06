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

        ChromeOptions options = new ChromeOptions();
//        options.addArguments("user-data-dir=C:\\Users\\saiku\\AppData\\Local\\Google\\Chrome\\User data\\");
//        options.addArguments("--profile-directory=Default");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");
        //To exclude "chrome handled by automation" info bar at top
//        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
//        options.addArguments("--headless");
      Map<String,Object> prefs=new HashMap<>();
      prefs.put("savefile.default_directory","./src/test/resources/downloads");
        prefs.put("download.default_directory","./src/test/resources/downloads");
        prefs.put("download.prompt_for_download",false);
//        prefs.put("profile.default_content_settings.popups",0);
//        prefs.put("profile.default_content_settings_values.automatic_downloads",1);
//        prefs.put("disable-popup-blocking",true);
        options.setExperimentalOption("prefs", prefs);

        switch (browserType.toLowerCase()) {
            case "chrome":
                DriverManager.setDriver();
                System.out.println("inside chrome case");
                break;
            case "ie":
//                driver = new InternetExplorerDriver();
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
