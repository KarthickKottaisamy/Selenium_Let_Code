package seleniumFunctions;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class capturingScreenShot {

	public static void main(String[] args) throws IOException {
		// Launch the Browser
		Basic.launchBrowser();

		// & Navigate to URL
		Basic.urlNavigation();

		// Opening WorkSpace
		Basic.openWorkSpace();

		// Click on Button
		WebElement button = Basic.driver.findElement(By.xpath("//a[text()=' Click ']"));
		button.click();

		// Capturing Entire DOm
		System.out.println("Capturing Entire DOM");
		Basic.domScreenShot();

		// Capturing the Section
		System.out.println("Capturing the Section");
		Basic.sectionScreenShot("//div[@class='content']");

		// Capturing the Button
		System.out.println("Capturing the Button");
		Basic.sectionScreenShot("//button[text()='How tall & fat I am?']");

		// Closing the Browser
		Basic.close();

	}

}
