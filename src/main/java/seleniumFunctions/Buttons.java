package seleniumFunctions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;

public class Buttons {

	public static void main(String[] args) {
		// Launch the Browser
		Basic.launchBrowser();

		// & Navigate to URL
		Basic.urlNavigation();

		// Opening WorkSpace
		Basic.openWorkSpace();

		// Click on Button
		WebElement button = Basic.driver.findElement(By.xpath("//a[text()=' Click ']"));
		button.click();

		// Fetching Location
		System.out.println("Fetching Location of the Button");
		WebElement location = Basic.driver.findElement(By.xpath("//button[@id='position']"));
		Point point = location.getLocation();
		System.out.println("Location is " + point);
		System.out.println("X point is " + point.getX());
		System.out.println("Y point is " + point.getY());

		// Fetching Color
		System.out.println("Fetching the color of the Button");
		WebElement color = Basic.driver.findElement(By.xpath("//button[@id='color']"));
		String btnColor = color.getCssValue("background-color");
		System.out.println("Button Color is " + btnColor);

		// Fetching the size
		System.out.println("Fetching the Size, Length & Width");
		WebElement size = Basic.driver.findElement(By.xpath("//button[@id='property']"));
		Dimension btnSize = size.getSize();
		System.out.println("Button Size is " + btnSize);
		System.out.println("Height is " + btnSize.getHeight());
		System.out.println("Width is " + btnSize.getWidth());

		// Fetching the size by getRect Method
		System.out.println("Fetching the size by getRect Method");
		Rectangle btnSize1 = size.getRect();
		Dimension size1 = btnSize1.getDimension();
		System.out.println(size1);

		// Check if Button is Disabled
		System.out.println("Checking for a Disabled Button");
		WebElement btnDisabled = Basic.driver.findElement(By.xpath("//button[@title='Disabled button']"));
		boolean isBtnDisabled = btnDisabled.isEnabled();
		if (isBtnDisabled) {
			System.out.println("Button is Enabled");
		} else {
			System.out.println("Button is Disabled");
		}

		// Holding a Button for few Seconds
		System.out.println("Holding a Button for few Seconds");
		WebElement btnHold = Basic.driver.findElement(By.xpath("//h2[' Button Hold!']"));
		System.out.println("Text Displayed Before Holding is " + btnHold.getText());
		Basic.actions.clickAndHold(btnHold).pause(Duration.ofSeconds(3)).release().perform();
		System.out.println("Text Displayed After Holding is " + btnHold.getText());

		// Closing the Browser
		Basic.close();
	}

}