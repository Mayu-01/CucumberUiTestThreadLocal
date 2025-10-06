package ca.eqbank.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class StepDefinitions{
    WebDriver driver=DriverManager.getDriver();
    String envUrl;
    WebDriverWait wait;

    @Given("User navigates to {}")
    public  void User_navigates_to_url(String url) throws InterruptedException {
//        driver= driver.get();
//        driver= (ThreadLocal<WebDriver>) Hooks.getDriver();
        url=Hooks.envUrl;
        driver.get(url);
        System.out.println("inside given of stepdefs");
        Thread.sleep(3000);
    }

    @When("User enters login information")
    public  void User_enters_login_information(DataTable table) throws InterruptedException {
        Map<String,String> nodes=table.asMap(String.class,String.class);
        for(Map.Entry<String,String> eachnode:nodes.entrySet()){
            String username=eachnode.getKey();
            String pwd=eachnode.getValue();
//            WebElement mob=driver.findElement(By.xpath("//input[@placeholder='Enter Mobile Number']"));
             wait=new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter Mobile Number']"))).sendKeys(pwd);
//            mob.click();
            System.out.println("mob clicked");
            Thread.sleep(3000);
//            mob.sendKeys(username);
            System.out.println("mob enetered");
            Thread.sleep(3000);
        }
    }

    @When("User clicks on login button")
    public void User_clicks_on_login_button() throws InterruptedException {
        System.out.println("inside login click");
        WebElement continueButn2=driver.findElement(By.cssSelector("[data-cy='continueBtn']"));
//        WebElement continueButn=driver.findElement(By.xpath("//*[@data-cy='continueBtn']/span"));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='btnContainer appendBottom25']"))).click();
//        System.out.println("button returned:   "+continueButn.getText());
//        WebElement continueButn1=driver.findElement(By.xpath("//*[@class='btnContainer appendBottom25']"));
//                ("capText font16"));
//                xpath("//*[@class='capText font16']"));
        Thread.sleep(3000);
//        JavascriptExecutor js=(JavascriptExecutor)driver;
//        js.executeScript("arguments[0].click",continueButn1);
//        Actions actions=new Actions(driver);
//        actions.moveToElement(continueButn1).click().build().perform();
        try {
            continueButn2.click();
            System.out.println("click did not work");
        }catch(Exception e){
            JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].click",continueButn2);
        }
        Actions actions=new Actions(driver);
        actions.moveToElement(continueButn2).click().build().perform();
     Thread.sleep(3000);
    }

    @Then("User should be navigated to login page")
    public void User_should_be_navigated_to_login_page(){

    }
}
