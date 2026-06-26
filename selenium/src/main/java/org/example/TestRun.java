package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.SocketOption;
import java.time.Duration;
import java.util.List;

public class TestRun {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

       /* driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println(driver.getTitle());

        String url=driver.getCurrentUrl();

        System.out.println("URL : "+url);

        driver.findElement(By.name("username")).sendKeys(("Admin"));
        driver.findElement(By.name("password")).sendKeys(("admin123"));
        //String pgS=driver.getPageSource();
        //System.out.println("Page Src : "+pgS);

        //driver.switchTo().newWindow(WindowType.TAB);

        //driver.get("https://www.google.com");


        driver.navigate().to("https://www.google.com");
        driver.navigate().back();
        System.out.println(driver.getTitle());
        driver.navigate().forward();
        driver.navigate().refresh();
        System.out.println(driver.getTitle());



        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement un = driver.findElement(By.name("username"));
        un.sendKeys("student");

        WebElement sub = driver.findElement(By.cssSelector("#submit"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", sub);

        WebElement pass = driver.findElement(By.id("password"));
      //  WebElement pass = driver.findElement(By.xpath("//*[@id='password']"));
        pass.sendKeys("Password123");
        sub.click();

        driver.get("https://www.google.com/");

        List<WebElement> hylink = driver.findElements(By.tagName("a"));
        for (WebElement w : hylink) {
            System.out.println(w.getText() + " : " + w.getDomAttribute("href"));
        }

       WebElement sw = driver.findElement(By.linkText("Gmail"));

        //WebElement sw = driver.findElement(By.partialLinkText("Search works"));
        sw.click();
        System.out.println("URL :" + driver.getCurrentUrl());
*/
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebElement un = driver.findElement(By.name("username"));
        System.out.println("Default Text Value :" + un.getDomAttribute("placeholder"));
        un.sendKeys("Admin");

        WebElement pass = driver.findElement(By.name("password"));
        System.out.println("Default :" + pass.getDomAttribute("placeholder"));
        pass.sendKeys("admin123");

        System.out.println("User typed " + pass.getDomProperty("value"));
        WebElement lgn = driver.findElement(By.xpath("//button[@type='submit']"));

        // WebElement lgn=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
        lgn.submit();


        driver.quit();


       /*
       driver.get("https://demoqa.com/automation-practice-form");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebElement firstname=driver.findElement(By.id("firstName"));

        //System.out.println(firstname.getDomAttribute("placeholder"));
        JavascriptExecutor js=(JavascriptExecutor) driver;
        //js.executeScript("arguments[0].value='Arjun';",firstname);

        //firstname.sendKeys("Arjun");

        System.out.println(firstname.getDomProperty("value"));

        firstname.clear();

        firstname.sendKeys("Akash");


        List<WebElement> cbLabels = driver.findElements(By.cssSelector(".form-check-label"));

        for (WebElement e : cbLabels) {
            String text = e.getText();
            System.out.println(text);

            if (text.equals("Reading") || text.equals("Music")) {
                js.executeScript("arguments[0].click();", e); // safer than normal click
            }
        }

        // ==========================
        // ✅ VERIFY SELECTION
        // ==========================

        WebElement reading = driver.findElement(By.id("hobbies-checkbox-2"));
        WebElement music = driver.findElement(By.id("hobbies-checkbox-3"));

        System.out.println("Reading selected: " + reading.isSelected());
        System.out.println("Music selected: " + music.isSelected());


        // driver.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div[1]/form/div[7]/div[2]/div[2]/label")).click();
        //driver.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div[1]/form/div[7]/div[2]/div[3]/label")).click();
*/
        //driver.quit();
    }


}
