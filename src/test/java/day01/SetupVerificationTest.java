package day01;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SetupVerificationTest {
    private WebDriver driver;
    @BeforeEach
    void setUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void verifySauceDemoTitle()
    {
        driver.get("https://www.saucedemo.com/");
        assertEquals("Swag Labs", driver.getTitle());

    }
    @AfterEach
    void tearDown()
    {
        if(driver!=null)
        {
            driver.quit();
        }
    }

}
