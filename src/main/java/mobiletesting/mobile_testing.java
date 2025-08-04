package mobiletesting;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import io.appium.java_client.android.AndroidDriver;

public class mobile_testing {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() throws MalformedURLException, URISyntaxException {
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:deviceName", "emulator-5554");
        dc.setCapability("appium:automationName", "UiAutomator2");
        dc.setCapability("appium:app", "C:\\apk\\democyclos 1.apk");
        dc.setCapability("appium:newCommandTimeout", 300);

        driver = new AndroidDriver(new java.net.URI("http://127.0.0.1:4726/").toURL(), dc);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void makePaymentFlow() {
        click(By.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button']"));

        type(By.className("android.widget.EditText"), "demo.cyclos.org");
        click(By.xpath("//android.widget.Button[@text='SUBMIT']"));

        type(By.xpath("//android.view.View[@resource-id='scrollableContent']/android.view.View[3]/android.view.View[1]/android.widget.EditText"), "demo");

        WebElement passwordField = waitForElement(By.xpath("//android.view.View[@resource-id='scrollableContent']/android.view.View[3]/android.view.View[2]/android.widget.EditText"));
        passwordField.click();
        passwordField.clear();
        passwordField.sendKeys("1234");

        click(By.xpath("//android.widget.Button[@text='LOGIN']"));
        click(By.xpath("//android.widget.Button[@text='NOT NOW']"));
        click(By.xpath("//android.widget.Button[@text='NOT NOW']"));
        click(By.xpath("//android.widget.Button[@text='A Payment']"));
        click(By.xpath("//android.widget.Button[contains(@text,'To User')]"));

        type(By.className("android.widget.EditText"), "demo one");
        click(By.xpath("//android.widget.Button[@text='SEARCH']"));
        click(By.xpath("//android.widget.TextView[@text='Demo one']"));

        type(By.xpath("//android.widget.EditText[@text='Amount in Units']"), "100");
        type(By.xpath("//android.view.View[@resource-id='scrollableContent']/android.view.View[2]/android.widget.EditText"), "Test");

        click(By.xpath("//android.widget.Button[@text='MAKE PAYMENT']"));
        click(By.xpath("//android.widget.Button[@text='CONFIRM']"));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Helper methods
    private WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void click(By locator) {
        waitForElement(locator).click();
    }

    private void type(By locator, String text) {
        WebElement element = waitForElement(locator);
        element.click();
        element.clear();
        element.sendKeys(text);
    }
}

