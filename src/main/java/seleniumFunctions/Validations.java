package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Validations {

	public static void main(String[] args) throws InterruptedException {
		// Launch the Browser
		Basic.launchBrowser();

		// & Navigate to URL
		Basic.urlNavigation();

		// Opening WorkSpace
		Basic.openWorkSpace();

		// Click on Frames
		Basic.implicitWait();
		WebElement button = Basic.driver.findElement(By.xpath("//a[text()=' Click ']"));
		button.click();

		// Checking isDisplayed Function
		System.out.println("Checking isDisplayed Function");
		WebElement button1 = Basic.driver.findElement(By.xpath("//button[text()='Goto Home']"));
		boolean displayed = button1.isDisplayed();
		if (displayed) {
			System.out.println("Button is Displayed");
		} else {
			System.out.println("Button is not Displayed");
		}

		// Checking isEnabled Function
		System.out.println("Checking isEnabled Function");
		boolean enabled = button1.isDisplayed();
		if (enabled) {
			System.out.println("Button is Enabled");
		} else {
			System.out.println("Button is not Enabled");
		}

		// Checking isEnabled Function on a Disabled Button
		System.out.println("Checking isEnabled Function on a Disabled Button");
		WebElement button2 = Basic.driver.findElement(By.xpath("//button[text()='Disabled']"));
		boolean enabled1 = button2.isEnabled();
		if (enabled1) {
			System.out.println("Button is Enabled");
		} else {
			System.out.println("Button is Disabled");
		}

		// Checking isSelected Function
		System.out.println("Checking isSelected Function");
		Basic.driver.navigate().back();
		Basic.implicitWait();
		Basic.driver.navigate().refresh();
		Thread.sleep(5000);
		WebElement radio = Basic.driver.findElement(By.xpath("//a[text()=' Toggle ']"));
		radio.click();
		WebElement select = Basic.driver.findElement(By.xpath("//input[@type='checkbox']"));
		boolean selected = select.isSelected();
		if (selected) {
			System.out.println("Button is Selected");
		} else {
			System.out.println("Button is Not Selected");
		}

		Basic.close();

	}

}
