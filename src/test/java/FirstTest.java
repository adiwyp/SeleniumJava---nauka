import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.time.Instant;

public class FirstTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://test.testowanie-oprogramowania.pl/");
        driver.findElement(By.xpath("//a[text()='Shop']")).click();
        driver.findElement(By.id("wp-block-search__input-1")).sendKeys("Postcard V1");
        driver.findElement(By.className("search-icon")).click();
        driver.findElement(By.name("quantity")).clear();
        driver.findElement(By.name("quantity")).sendKeys("1");
        driver.findElement(By.name("add-to-cart")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("VIEW CART"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.cart-collaterals a.checkout-button.button.alt.wc-forward"))).click();


        Thread.sleep(2000);

        driver.quit();


    }
}
