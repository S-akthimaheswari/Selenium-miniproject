package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;
import utils.ScreenshotUtil;


import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class SkillsPage {

    WebDriver driver;

    public SkillsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addSkill(String skill) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        //Navigate properly
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()= 'Qualifications ']/i"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Skills']/parent::li"))).click();

        //Click Add button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']"))).click();

        //Enter Skill Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//label[text()='Name']/parent::div/following-sibling::div/input")))
                .sendKeys(skill);

        //Description
        driver.findElement(By.xpath("//textarea"))
                .sendKeys("Demo Skill Description");

        //Save
        driver.findElement(By.xpath("//button[text()=' Save ']")).click();

        ScreenshotUtil.capture(driver, "Skill_Added");
    }

    public void deleteSkill(String skill) {

        List<WebElement> rows = driver.findElements(
                By.xpath("//div[@class='oxd-table-body']//div[@role='row']")
        );



        for (WebElement row : rows) {


            if (row.getText().contains(skill)) {


                ScreenshotUtil.capture(driver, "Skill_Before_Delete");

                row.findElement(By.xpath(".//i[contains(@class,'bi-trash')]")).click();

                driver.findElement(By.xpath("//button[text()=' Yes, Delete ']")).click();


                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


                wait.until(ExpectedConditions.invisibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'oxd-loading-spinner')]")
                ));


                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='oxd-table-body']")
                ));


                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("window.scrollTo(0, 0);");



                ScreenshotUtil.capture(driver, "Skill_After_Delete");


                break;
            }
        }
    }
}
