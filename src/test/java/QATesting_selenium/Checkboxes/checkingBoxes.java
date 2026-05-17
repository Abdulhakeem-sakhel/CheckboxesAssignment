package QATesting_selenium.Checkboxes;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class checkingBoxes {
	public static final String URL = "https://www.ironspider.ca/forms/checkradio.htm";
	
	public static final String RED_CHECKBOX_XPATH = "//input[@value = 'red']";
	
	WebDriver driver = null;
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.get(URL);
	}
	
	@Test
	public void checkingAndUncheckingBoxes() {
		WebElement checkBox = driver.findElement(By.xpath(RED_CHECKBOX_XPATH));
		assertFalse(checkBox.isSelected());
		
		checkBox.click();
		assertTrue(checkBox.isSelected());
		
		checkBox.click();
		assertFalse(checkBox.isSelected());
	}

	@AfterClass
	public void tearDown() {
		if(driver != null) {
			driver.quit();
		}
	}
	
}
