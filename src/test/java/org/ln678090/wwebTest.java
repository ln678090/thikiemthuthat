//package org.ln678090;
//
//import org.junit.jupiter.api.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//import static org.junit.jupiter.api.Assertions.*;
////@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//class wwebTest {
//
//    @BeforeEach
//    void setUp() {
//    }
//
//    @AfterEach
//    void tearDown() {
//    }
//
//    @Test
////    @Order(1)
//    void wwebTest() {
//        ChromeOptions  options = new ChromeOptions();
//       if(System.getenv("CI") != null) {
//           options.addArguments("--headless");
//           options.addArguments("--disable-dev-shm-usage");
//           options.addArguments("--no-sandbox");
//       }
//        WebDriver driver= new ChromeDriver(options);
//        driver.get("https://vitimex.com.vn/");
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        driver.manage().window().maximize();
//        // bat f12
//
//        try {
////            driver.findElement(By.xpath("//a[contains(text(),'<span>ÁO NAM</span>')]")).click();
//
////            driver.findElement(By.xpath("//a[@data-id='js-click-menumobile']")).click();
//
//            WebElement aoNam = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/collections/ao-nam']")));
//            aoNam.click();
//  WebElement aoSoMi = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/products/ao-so-mi-ngan-tay-nam-vat-bang-dang-om-vua-slimfit-vitimex-asb-7825']")));
//            aoSoMi.click();
//////            WebElement btnAddToCart = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='btn-addtocart']")));
//////            btnAddToCart.click();
////    fall        WebElement size38 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@class='aspect-ratio' and @data-value='38']")));
////        fall    driver.findElement(By.xpath("//label[@class='aspect-ratio' and @data-value='38']")).click();
////          fall  size38.click();
////            WebElement btnAddToCartModal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='modal-btn-addtocart']")));
////            btnAddToCartModal.click();
//// cliock <label class="aspect-ratio" data-value="38">38</label>
//            WebElement size38 = wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//label[@class='aspect-ratio' or  @data-value='38' or text()='38']"))));
//            size38.click();
////            WebElement btnAddToCart = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='btn-addtocart']")));
////            btnAddToCart.click();
//
//         // fall   WebElement addToCartButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@aria-label='Thêm vào giỏ']")));
////            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButton);
//            WebElement addToCartButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@aria-label='Thêm vào giỏ']")));
//            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButton);
//
//
//
//
//
//
//        }finally {
////            driver.quit();
//        }
//    }
//}