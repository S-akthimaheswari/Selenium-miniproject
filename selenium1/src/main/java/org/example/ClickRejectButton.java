import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class ClickRejectButton {

    public static <WebDriver, WebDriverWait, WebElement> void main(String[] args) {

        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://example.com"); // 👉 Replace with your URL

        // Maximize browser (optional)
        driver.manage().window().maximize();

        // Wait for element
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Locate and click Reject button
        WebElement rejectButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Reject')]")
                )
        );

        rejectButton.click();

        // Optional delay
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close browser
        driver.quit();
    }
}

