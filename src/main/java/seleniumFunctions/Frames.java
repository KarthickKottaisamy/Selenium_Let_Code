package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class Frames {

	public static void main(String[] args) {
		// Launch the Browser
		Basic.launchBrowser();

		// & Navigate to URL
		Basic.urlNavigation();

		// Opening WorkSpace
		Basic.openWorkSpace();

		// Click on Frames
		Basic.implicitWait();
		WebElement frame = Basic.driver.findElement(By.xpath("//a[text()=' Inner HTML ']"));
		frame.click();

		// Entering the name without switching Frame
		System.out.println("Entering the name without switching Frame");
		try {
			WebElement name = Basic.driver.findElement(By.xpath("//input[@placeholder='Enter name']"));
			name.sendKeys("Maari");
		} catch (NoSuchElementException e) {
			System.out.println("If frame not Switched " + e);
		}

		// Switching to another frame using index
		System.out.println("Switching to another frame using index");
		Basic.driver.switchTo().frame(0);
		Basic.implicitWait();
		System.out.println("Entering the Name After Switching");
		WebElement name = Basic.driver.findElement(By.xpath("//input[@placeholder='Enter name']"));
		name.sendKeys("Maari");

		// Switching to Parent frame
		System.out.println("Switching to Parent frame");
		Basic.driver.switchTo().parentFrame();
		Basic.implicitWait();
		System.out.println("Entering the lastName to check which frame currently it is");
		try {
			WebElement lastName = Basic.driver.findElement(By.xpath("//input[@placeholder='Enter email']"));
			lastName.sendKeys("K");
		} catch (NoSuchElementException e) {
			System.out.println("Currently it is in Parent Frame so " + e);
		}
		System.out.println("Switching Frame Again using Id or Name");
		Basic.driver.switchTo().frame("firstFr");
		Basic.implicitWait();
		System.out.println("Entering the Last Name After Switching");
		WebElement lastName = Basic.driver.findElement(By.xpath("//input[@placeholder='Enter email']"));
		lastName.sendKeys("K");

		// Switching to Parent frame using defaultContent
		System.out.println("Switching to Parent frame using defaultContent");
		Basic.driver.switchTo().defaultContent();
		Basic.implicitWait();
		System.out.println("Entering the Email to check which frame currently it is");
		try {
			WebElement email = Basic.driver.findElement(By.xpath("//input[@placeholder='Enter email']"));
			email.sendKeys("maari@email.com");
		} catch (NoSuchElementException e) {
			System.out.println("Currently it is in Parent Frame so " + e);
		}
		System.out.println("Switching Frame Again using xpath");
		Basic.implicitWait();
		Basic.driver.switchTo().frame("firstFr");
		Basic.implicitWait();
		WebElement emailFrame = Basic.driver.findElement(By.xpath("//iframe[@src='innerframe']"));
		Basic.driver.switchTo().frame(emailFrame);
		Basic.implicitWait();
		System.out.println("Entering the Email After Switching");
		WebElement email = Basic.driver.findElement(By.xpath("//input[@placeholder='Enter email']"));
		email.sendKeys("maari@email.com");
		
		//Switching to Default Before Closing
		Basic.driver.switchTo().defaultContent();


		Basic.close();

	}

}
