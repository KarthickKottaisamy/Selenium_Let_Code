package seleniumFunctions;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Basic {
	static ChromeDriver driver = new ChromeDriver();
	static Actions actions = new Actions(driver);

	public static void launchBrowser() {
		//System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		driver.manage().window().maximize();
	}

	public static void urlNavigation() {
		driver.get("https://letcode.in/");
	}

	public static void openWorkSpace() {
		WebElement element = driver.findElement(By.xpath("//a[text()='Work-Space']"));
		element.click();
	}

	public static void domScreenShot() throws IOException {
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		File image = Basic.driver.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshots/img_" + timeStamp + ".png");
		FileHandler.copy(image, destination);
	}

	public static void btnScreenShot(String btn) throws IOException {
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		WebElement element = Basic.driver.findElement(By.xpath(btn));
		File image = element.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshots/img_" + timeStamp + ".png");
		FileHandler.copy(image, destination);
	}

	public static void sectionScreenShot(String section) throws IOException {
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		WebElement element = Basic.driver.findElement(By.xpath(section));
		File image = element.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshots/img_" + timeStamp + ".png");
		FileHandler.copy(image, destination);
	}

	public static void implicitWait() {
		Basic.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public static void acceptAlert() {
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	public static void dismissAlert() {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}

	public static String getTextAlert() {
		Alert alert = driver.switchTo().alert();
		return alert.getText();

	}

	public static void sendKeysAlert(String x) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(x);
	}

	public static String selectByVisibleText(WebElement x, String y) {
		Select select = new Select(x);
		select.selectByVisibleText(y);
		WebElement selectedText = select.getFirstSelectedOption();
		return selectedText.getText();
	}

	public static void deSelectByVisibleText(WebElement x, String y) {
		Select select = new Select(x);
		select.selectByVisibleText(y);
	}

	public static String selectByIndex(WebElement x, int y) {
		Select select = new Select(x);
		select.selectByIndex(y);
		WebElement selectedText = select.getFirstSelectedOption();
		return selectedText.getText();
	}

	public static void deSelectByIndex(WebElement x, int y) {
		Select select = new Select(x);
		select.selectByIndex(y);
	}

	public static String selectByValue(WebElement x, String y) {
		Select select = new Select(x);
		select.selectByValue(y);
		WebElement selectedText = select.getFirstSelectedOption();
		return selectedText.getText();
	}

	public static void deSelectByValue(WebElement x, String y) {
		Select select = new Select(x);
		select.selectByValue(y);
	}

	public static void checkMultipe(WebElement x) {
		Select select = new Select(x);
		if (select.isMultiple()) {
			System.out.println("Multipe Option can be Selected");
		} else {
			System.out.println("Only One Option can be Selected");
		}
	}

	public static void printAllSelected(WebElement x) {
		Select select = new Select(x);
		List<WebElement> element = select.getAllSelectedOptions();
		for (int i = 0; i < element.size(); i++) {
			WebElement option = element.get(i);
			System.out.println(option.getText());
		}
	}

	public static void printAllOption(WebElement x) {
		Select select = new Select(x);
		List<WebElement> element = select.getOptions();
		for (int i = 0; i < element.size(); i++) {
			WebElement option = element.get(i);
			System.out.println(option.getText());
		}
	}

	public static void close() {
		driver.quit();
		// driver.close();
	}

}
