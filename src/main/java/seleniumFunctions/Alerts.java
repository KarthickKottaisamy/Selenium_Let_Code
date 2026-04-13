package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebElement;

public class Alerts {

	public static void main(String[] args) {
		// Launch the Browser
		Basic.launchBrowser();

		// & Navigate to URL
		Basic.urlNavigation();

		// Opening WorkSpace
		Basic.openWorkSpace();

		// Click on Alerts
		Basic.implicitWait();
		WebElement alert = Basic.driver.findElement(By.xpath("//a[text()=' Dialog ']"));
		alert.click();

		// Simple Alert
		System.out.println("Clicking the Simple Alert");
		WebElement simpleAlert = Basic.driver.findElement(By.xpath("//button[@id='accept']"));
		simpleAlert.click();

		// Capturing the Alert Text
		String simpleAlertText = Basic.getTextAlert();
		System.out.println("Accept Alert Text = " + simpleAlertText);

		// Accepting the Simple Alert
		Basic.acceptAlert();
		System.out.println("Alert Accepted");

		// Confirm Alert
		System.out.println("Clicking on Confirm Alert");
		WebElement confirmAlert = Basic.driver.findElement(By.xpath("//button[@id='confirm']"));
		confirmAlert.click();

		// Capturing the Alert Text
		String confirmAlertText = Basic.getTextAlert();
		System.out.println("Confirm Alert Text = " + confirmAlertText);

		// Dismissing the Confirm Alert
		Basic.dismissAlert();
		System.out.println("Alert Dismissed");

		// Alert with Text Input
		System.out.println("Clicking on Prompt Alert");
		WebElement promptAlert = Basic.driver.findElement(By.xpath("//button[@id='prompt']"));
		promptAlert.click();

		// Capturing the Alert Text
		String promptAlertText = Basic.getTextAlert();
		System.out.println("Prompt Alert Text = " + promptAlertText);

		// Passing the Text
		Basic.sendKeysAlert("Maari");
		Basic.acceptAlert();

		// Extracting the value after passing the Text
		System.out.println("Extracting the value after passing the Text");
		String text = Basic.driver.findElement(By.xpath("//p[@id='myName']")).getText();
		System.out.println(text);

		// Modern Alert
		System.out.println("Checking the Popup is Alert or Not");
		WebElement modernAlert = Basic.driver.findElement(By.xpath("//button[@id='modern']"));
		modernAlert.click();

		try {
			Basic.acceptAlert();
			System.out.println("Alert Accepted");
		} catch (NoAlertPresentException e) {
			System.out.println("The Pop Up is not an Alert");
			System.out.println(e);
		}

		Basic.close();

	}

}
