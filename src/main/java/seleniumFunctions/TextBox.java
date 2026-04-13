package seleniumFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBox {

	public static void main(String[] args) throws InterruptedException {
		// Launch the Browser
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Navigate to URL
		driver.get("https://letcode.in/");

		// Click on the WorkSpace
		WebElement element = driver.findElement(By.xpath("//a[text()='Work-Space']"));
		element.click();

		// Click on Input Tile
		WebElement element1 = driver.findElement(By.xpath("//a [text()=' Edit ']"));
		element1.click();

		// Send Keys = Entering full Name
		WebElement name = driver.findElement(By.xpath("//input [@id='fullName']"));
		name.sendKeys("Harry Potter");

		// Append and Text & Click Tab
		WebElement append = driver.findElement(By.xpath("//input [@id='join']"));
		append.sendKeys("Person", Keys.TAB);

		// Getting the Existing Value
		WebElement getAttribute = driver.findElement(By.xpath("//input [@id='getMe']"));
		String ExistingText = getAttribute.getAttribute("value");
		System.out.println("The Exixting Value is " + ExistingText);

		// Clear Text
		WebElement clearText = driver.findElement(By.xpath("//input [@id='clearMe']"));
		clearText.clear();

		// Checking the Field is Editable
		WebElement enablement = driver.findElement(By.xpath("//input [@id='noEdit']"));
		boolean enabled = enablement.isEnabled();
		if (enabled == false) {
			System.out.println("The field is disabled");
		} else {
			System.out.println("The field is enabled");
		}

		// Check for ReadOnly Text
		WebElement readOnly = driver.findElement(By.xpath("//input [@id='dontwrite']"));
		String isEnabled = readOnly.getAttribute("ReadOnly");
		if (isEnabled != null) {
			System.out.println("The given value is ReadOnly");
		} else {
			System.out.println("The given value is editable");
		}

		// Closing the Tab
		driver.quit();

	}

}
