package orangehrm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
public class TestNGLogin 
{
	WebDriver driver;

	@BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testLogin() {
        driver.get("https://example.com/login"); // 🔁 Replace with real URL

        WebElement username = driver.findElement(By.id("username")); // Replace with actual ID
        WebElement password = driver.findElement(By.id("password")); // Replace with actual ID
        WebElement loginBtn = driver.findElement(By.id("login"));    // Replace with actual ID

        username.sendKeys("testuser");
        password.sendKeys("password123");
        loginBtn.click();

        // Example check: verifying login success message or URL
        String expectedUrl = "https://example.com/dashboard";
        String actualUrl = driver.getCurrentUrl();

        Assert.assertEquals(actualUrl, expectedUrl, "Login failed - URL mismatch");
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    
    }}

