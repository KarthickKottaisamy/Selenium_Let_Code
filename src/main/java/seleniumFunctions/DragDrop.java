package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DragDrop {

	public static void main(String[] args) throws InterruptedException {
		// Launch the Browser
		Basic.launchBrowser();

		// & Navigate to URL
		Basic.urlNavigation();

		// Opening WorkSpace
		Basic.openWorkSpace();

		// Click on Drag
		Basic.implicitWait();
		Thread.sleep(5000);
		WebElement dragDrop = Basic.driver.findElement(By.xpath("//a[text()=' AUI - 2 ']"));
		dragDrop.click();

		// Drag and Drop when Source and Destination is Available
		Basic.implicitWait();
		System.out.println("Drag and Drop when Source and Destination is Available");
		WebElement source = Basic.driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement destination = Basic.driver.findElement(By.xpath("//div[@id='droppable']"));
		Basic.actions.dragAndDrop(source, destination);

		Basic.close();

	}

}
