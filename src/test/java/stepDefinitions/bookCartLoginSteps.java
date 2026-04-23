package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class bookCartLoginSteps {
    WebDriver driver;
    @Given("the user is on the Book Cart login page")
    public void theUserIsOnTheBookCartLoginPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://bookcart.azurewebsites.net/login");
    }
    @When("the user enters the username {string} and password {string}")
    public void theUserEntersTheUsernameAndPassword(String username, String password) {
        driver.findElement(By.xpath("// input[@placeholder= 'Username']")).sendKeys(username);
        driver.findElement(By.xpath("// input[@placeholder= 'Password']")).sendKeys(password);
    }
    @When("clicks the login button")
    public void clicksTheLoginButton() {
        driver.findElement(By.xpath("//span[text()='Login']")).click();
       try{
           Thread.sleep(5000);
       } catch (Exception e) {
       }
    }
    @Then("the login attempt should result in a {string}")
    public void theLoginAttemptShouldResultInA(String string) {
    String title = driver.getTitle();
    System.out.println(title);
    if(title.equals("Home")){
        System.out.println("Login is Success");
    }else{
        System.out.println("Login is not Success");
    }
    driver.quit();
    }
}
