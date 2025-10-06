package ca.eqbank.stepdefs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {

    public static ThreadLocal<WebDriver> driver=new ThreadLocal<>();

    public static void setDriver(){
        driver.set(new ChromeDriver());
    }
    public static WebDriver getDriver(){
        return driver.get();
    }
}
