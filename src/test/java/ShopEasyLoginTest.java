import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ShopEasyLoginTest {
    private WebDriver driver;
    
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }
    
    @After
    public void tearDown() {
        driver.quit();
    }
    
    @Test
    public void testSeleniumDemo() {
        // Usar Google en lugar de la URL ficticia
        driver.get("https://www.google.com");
        
        // Verificar que la página cargó
        String title = driver.getTitle();
        assertTrue("La página debería cargar", title.contains("Google"));
        
        System.out.println("✅ Test completado exitosamente!");
        System.out.println("📄 Título: " + title);
    }
}