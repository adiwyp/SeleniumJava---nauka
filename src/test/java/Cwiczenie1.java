import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

public class Cwiczenie1 {



        WebDriver driver;

        @BeforeMethod // adnotacje TestNG
        public void beforeMethod () {
            driver = new ChromeDriver();
        }

        @Test // adnotacja
        public void firstTest () {

                    driver.navigate().to("https://selenium.dev/"); // przechodzimy na stronę selenium.dev
            String pageTitle = driver.getTitle(); // zapisuje tytuł strony w zmiennej pageTitle
            assertTrue(pageTitle.contains("Selenium")); // sprawdzenie czy tytuł strony jest równy zmiennej pageTitle.
        }

        @AfterMethod // adnotacja
        public void afterMethod () {

            driver.close();
            driver.quit();
        }
    }



