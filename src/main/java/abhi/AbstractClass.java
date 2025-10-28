package abhi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AbstractClass {
	

	public static void main(String[] args) {
		//WebDriverManager.chromedriver().setup(); // This line handles the driver setup
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        // ... perform actions
        driver.quit();
	}
}
