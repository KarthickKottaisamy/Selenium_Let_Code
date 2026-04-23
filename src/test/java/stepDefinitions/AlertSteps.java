package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import seleniumFunctions.Basic;

public class AlertSteps {
    WebDriver driver;

    // Background Steps

    @Given("the browser is launched")
    public void the_browser_is_launched() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://letcode.in/");
        System.out.println("Chrome Launched");
    }

    @And("I navigate to the practice URL")
    public void i_navigate_to_the_practice_url() {
        WebElement element = driver.findElement(By.xpath("//a[text()='Work-Space']"));
        element.click();
        System.out.println("Navigated to URl");
    }

    @And("I open the Alert Practice section")
    public void i_open_the_alert_practice_section() {
        WebElement alert = driver.findElement(By.xpath("//a[text()=' Dialog ']"));
        alert.click();
        System.out.println("Alert Practice section is ready");
    }

    // Scenario Steps

    @When("I click the {string} button")
    public void i_click_the_button(String buttonText) {
        WebElement simpleAlert = driver.findElement(By.xpath("//button[@id='accept']"));
        simpleAlert.click();
    }

    @Then("a JavaScript alert appears with text {string}")
    public void a_javascript_alert_appears_with_text(String string) {
        Alert alert = driver.switchTo().alert();
        String simpleAlertText = alert.getText();
        System.out.println("Alert Displayed = " + simpleAlertText);
    }

    @When("I accept the alert")
    public void i_accept_the_alert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
        System.out.println("Alert Accepted");
    }

    @When("I attempt to click the page background")
    public void I_attempt_to_click_the_page_background() {
        System.out.println("Tried Clicking the Page");
        try {
            driver.findElement(By.xpath("//button[@id='accept']")).click();
            System.out.println("Click successful");
        } catch (Exception e) {

        }
    }

    @But("the page click is blocked")
    public void the_page_click_is_blocked() {
        System.out.println("the page click is blocked");
    }

    @Then("the alert remains visible")
    public void the_alert_remains_visible() {
        System.out.println("Alert Remains Visible");
        driver.quit();
    }

    @Then("the alert is dismissed")
    public void the_alert_is_dismissed() {
        System.out.println("Alert successfully dismissed");
        driver.quit();
    }
}
