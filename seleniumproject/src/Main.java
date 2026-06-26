import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {

        // Set path to ChromeDriver (update path accordingly)
        //System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        // Create WebDriver instance
        WebDriver driver = new ChromeDriver();
        // Open a website
        driver.get("https://www.google.com");

        WebElement element = driver.findElement(By.xpath("//[@type='submit']"));
        element.click();
        // Print page title
       // System.out.println("Page Title: " + driver.getTitle());
        //WebElement ele = driver.findElement(By.className("gLFyf"));
      //  ele.sendKeys("hi");
        // System.out.println(ele.getAttribute("className"));
        // Close the browser


        //driver.quit()}
    }
}