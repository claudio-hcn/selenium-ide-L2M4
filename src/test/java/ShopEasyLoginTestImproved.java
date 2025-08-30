import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class ShopEasyLoginTestImproved {
    private WebDriver driver;
    private WebDriverWait wait;
    
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }
    
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    @Test
    public void testMejorado() {
        driver.get("https://www.google.com");
        
        // Con espera explícita (MEJORA)
        wait.until(ExpectedConditions.titleContains("Google"));
        
        String title = driver.getTitle();
        assertTrue("La página debería cargar", title.contains("Google"));
        
        System.out.println("✅ Test MEJORADO completado!");
    }
}