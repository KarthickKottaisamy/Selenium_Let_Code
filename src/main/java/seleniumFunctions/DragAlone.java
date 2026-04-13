package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DragAlone {

	public static void main(String[] args) throws InterruptedException {
		// Launch the Browser
		Basic.launchBrowser();

		// & Navigate to URL
		Basic.urlNavigation();

		// Opening WorkSpace
		Basic.openWorkSpace();

		// Click on Drop
		Basic.implicitWait();
		Thread.sleep(5000);
		WebElement dragDrop = Basic.driver.findElement(By.xpath("//a[text()=' AUI - 1 ']"));
		dragDrop.click();

		// Drag and Drop when Source is Available and Destination is NotAvailable
		Basic.implicitWait();
		System.out.println("Drag and Drop when Source is Available and Destination is NotAvailable");
		WebElement source = Basic.driver.findElement(By.xpath("//div[@id='sample-box']"));
		Basic.actions.dragAndDropBy(source, 50 , 100);

		Basic.close();

	}

}
