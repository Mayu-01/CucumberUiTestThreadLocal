package ca.eqbank.stepdefs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    public static ThreadLocal<WebDriver> threadLocal=new ThreadLocal<>();

    public static void setChromeDriver(){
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

        threadLocal.set(new ChromeDriver(options));
    }
    public static void setIeDriver(){
        threadLocal.set(new EdgeDriver());
    }
    public static void setFfDriver(){
        threadLocal.set(new FirefoxDriver());
    }
    public static WebDriver getDriver(){
        return threadLocal.get();
    }
}
