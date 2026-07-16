package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;
import utils.ExcelUtil;


public class LocationPage {

    WebDriver driver;

    public LocationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addLocation() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        //Read from Excel
        String name = ExcelUtil.getData("Location", 1, 0);
        String city = ExcelUtil.getData("Location", 1, 1);
        String state = ExcelUtil.getData("Location", 1, 2);
        String zip = ExcelUtil.getData("Location", 1, 3);
        String phone = ExcelUtil.getData("Location", 1, 4);
        String fax = ExcelUtil.getData("Location", 1, 5);
        String address = ExcelUtil.getData("Location", 1, 6);
        String notes = ExcelUtil.getData("Location", 1, 7);

        //Navigation
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//nav[@class='oxd-topbar-body-nav']/ul/li[3]/span"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ul[@class='oxd-dropdown-menu']/li[2]"))).click();

        // Add
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()=' Add ']"))).click();

        //Fill form USING EXCEL DATA

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//label[text()='Name']/following::input[1]")))
                .sendKeys(name);

        driver.findElement(By.xpath("//label[text()='Name']/following::input[2]"))
                .sendKeys(city);

        driver.findElement(By.xpath("//label[text()='Name']/following::input[3]"))
                .sendKeys(state);

        driver.findElement(By.xpath("//label[text()='Name']/following::input[4]"))
                .sendKeys(zip);

        //Country
        WebElement countryDropdown = driver.findElement(By.xpath(
                "//label[text()='Country']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]"
        ));

        countryDropdown.click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='option']//span[text()='India']"))).click();

        //More fields
        driver.findElement(By.xpath("//label[text()='Name']/following::input[5]"))
                .sendKeys(phone);

        driver.findElement(By.xpath("//label[text()='Name']/following::input[6]"))
                .sendKeys(fax);

        driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[7]/div/div[2]/textarea"))
                .sendKeys(address);

        driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[8]/div/div[2]/textarea"))
                .sendKeys(notes);


        //Save
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    public void deleteLocation(String name) {

        List<WebElement> cards = driver.findElements(
                By.xpath("//div[contains(@class,'oxd-table-card')]")
        );

        for (WebElement card : cards) {

            if (card.getText().contains(name)) {

                //Scroll to element
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView(true);", card);

                //Click delete icon
                card.findElement(By.xpath(".//i[contains(@class,'bi-trash')]")).click();

                //Confirm delete
                driver.findElement(By.xpath("//button[text()=' Yes, Delete ']")).click();

                break;
            }
        }
    }
}
