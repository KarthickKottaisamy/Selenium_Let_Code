package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DropDown {

	public static void main(String[] args) {
		// Launch the Browser
				Basic.launchBrowser();

				// & Navigate to URL
				Basic.urlNavigation();

				// Opening WorkSpace
				Basic.openWorkSpace();

				// Click on DropDown
				Basic.implicitWait();
				System.out.println("Clicking in Drop Down");
				WebElement dropDown = Basic.driver.findElement(By.xpath("//a[text()=' Drop-Down ']"));
				dropDown.click();
				
				//Selecting an Apple using Visible Text
				System.out.println("Selecting an Apple using Visible Text");
				WebElement visibleText = Basic.driver.findElement(By.xpath("//select[@id='fruits']"));
				Basic.selectByVisibleText(visibleText, "Apple");
				System.out.println("Printing the Selected Value");
				WebElement selectedText = Basic.driver.findElement(By.xpath("//p[@class='subtitle']"));
				String selectedValue = selectedText.getText();
				System.out.println(selectedValue);
				
				//Selecting India using Value
				System.out.println("Selecting India using Value");
				WebElement value = Basic.driver.findElement(By.xpath("//select[@id='country']"));
				System.out.println("Printing the Value using getFirstSelectedOption");
				System.out.println(Basic.selectByValue(value, "India"));
				
				//Checking if we can Select Multiple
				System.out.println("Checking if we can Select Multiple");
				WebElement index = Basic.driver.findElement(By.xpath("//select[@id='superheros']"));
				Basic.checkMultipe(index);
				Basic.selectByIndex(index, 2);
				Basic.selectByValue(index, "bt");
				Basic.printAllSelected(index);
				
				//Printing all Option Available
				System.out.println("Printing all Option Available");
				WebElement element = Basic.driver.findElement(By.xpath("//select[@id='lang']"));
				Basic.printAllOption(element);
				
	}

}
