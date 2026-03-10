import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class XpathCSSselector {

    // cwiczenie z wykorzystaniem lokatorów Xpath i CSSselector

    WebDriver driver;

    @BeforeMethod
    void beforeTest() {
        driver = new ChromeDriver();
    }

    @Test
    void FirstTest() {
        driver.navigate().to("https://przyklady.javastart.pl/jpetstore/actions/Catalog.action");
        driver.findElement(By.xpath("//div[@id='../images/logo-topbar.gif']")); // 1
        // driver.findElement(By.cssSelector("img[src='../images/logo-topbar.gif']")); //1
        driver.findElement(By.cssSelector("img[name='img_cart']")); //2
        driver.findElement(By.xpath("//a[text()='Sign In']")); // 3
        driver.findElement(By.cssSelector("a[href='../help.html']")); // 4
        driver.findElement(By.xpath("//input[@name='keyword']")); // 5
        driver.findElement(By.cssSelector("input[name='searchProducts']")); //6
        driver.findElement(By.cssSelector("img[src='../images/sm_fish.gif']")); //7
        driver.findElement(By.cssSelector("img[src='../images/sm_dogs.gif']")); //8
        driver.findElement(By.cssSelector("img[src='../images/sm_reptiles.gif']")); //9
        driver.findElement(By.cssSelector("img[src='../images/sm_cats.gif']")); // 10
        driver.findElement(By.cssSelector("img[src='../images/sm_birds.gif']")); // 11
        driver.findElement(By.cssSelector("img[src='../images/fish_icon.gif']")); // 12
        driver.findElement(By.cssSelector("img[src='../images/dogs_icon.gif']")); // 13
        driver.findElement(By.cssSelector("img[src='../images/cats_icon.gif']")); // 14
        driver.findElement(By.cssSelector("img[src='../images/reptiles_icon.gif']")); // 15
        driver.findElement(By.cssSelector("img[src='../images/birds_icon.gif']")); // 16
        driver.findElement(By.xpath("//img[@src='../images/splash.gif']")); //17
        driver.findElement(By.xpath("//a[@href='http://www.mybatis.org']")); // 18
    }

    @Test
    void SecondTest(){
        driver.navigate().to("https://przyklady.javastart.pl/jpetstore/actions/Account.action?newAccountForm=");
        driver.findElement(By.name("username")).sendKeys("JanKowalski123"); //1
        driver.findElement(By.name("password")).sendKeys("1234567890"); //2
        driver.findElement(By.name("repeatedPassword")).sendKeys("1234567890"); //3
        driver.findElement(By.name("account.languagePreference")); //4
        driver.findElement(By.name("account.favouriteCategoryId")); //5
        driver.findElement(By.name("account.listOption")).click(); //6
        driver.findElement(By.name("account.bannerOption")).click(); //7
        driver.findElement(By.name("newAccount")); //8


    }
        @AfterMethod
        void AfterTest() {
         driver.quit();
        }


    }


