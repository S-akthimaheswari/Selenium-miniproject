package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class JobPage {

    WebDriver driver;

    public JobPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addJob(String jobName) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Admin
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Admin']")
        )).click();

        // Click Job dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/div/div[1]/div[1]/header/div[2]/nav/ul/li[2]/span/i")
        )).click();

        // Click Job Categories
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")
        )).click();

        // Add job
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()=' Add ']")

        )).click();

        driver.findElement(By.xpath("//div[@class='oxd-form-row']/div/div[2]/input")).sendKeys(jobName);

        driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
    }

    public void deleteJob(String jobName) {
        deleteFromTable(jobName);
    }

    private void deleteFromTable(String value) {

        List<WebElement> rows = driver.findElements(
                By.xpath("//div[@class='oxd-table-body']//div[@role='row']")
        );

        for (WebElement row : rows) {
            if (row.getText().contains(value)) {
                row.findElement(By.xpath(".//i[contains(@class,'bi-trash')]")).click();
                driver.findElement(By.xpath("//button[text()=' Yes, Delete ']")).click();
                break;
            }
        }
    }
}