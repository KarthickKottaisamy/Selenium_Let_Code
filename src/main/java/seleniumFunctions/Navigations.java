package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Navigations {
	public static void main(String[] arg) {
		// Launch the Browser
		Basic.launchBrowser();
		
		// & Navigate to URL
		Basic.urlNavigation();
		
		// Opening WorkSpace
		Basic.openWorkSpace();
		
		// Click on Button
		WebElement button = Basic.driver.findElement(By.xpath("//a[text()=' Click ']"));
		button.click();
		
		// Driver Navigation Functions
		String currentURL = Basic.driver.getCurrentUrl();
		System.out.println("Current URL is "+currentURL);
		
		//Clicking on Home Button
		System.out.println("Clicking on Home Button");
		WebElement homeButton = Basic.driver.findElement(By.xpath("//button[@id='home']"));
		homeButton.click();
		
		//Comparing URL's
		//System.out.println("Comparing URL's");
		String homeURL = Basic.driver.getCurrentUrl();
		System.out.println("Home URL is "+homeURL);
		
		//Navigations
		System.out.println("Navigate Back");
		Basic.driver.navigate().back();
		
		System.out.println("Navigate Forward");
		Basic.driver.navigate().forward();
		
		System.out.println("Navigate To");
		Basic.driver.navigate().to("https://letcode.in/");
		String presentURL = Basic.driver.getCurrentUrl();
		System.out.println("Present URL is "+presentURL);
		
		// Closing the Browser
		Basic.close();
	}

}
