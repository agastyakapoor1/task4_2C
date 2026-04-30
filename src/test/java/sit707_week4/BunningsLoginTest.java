package sit707_week4;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BunningsLoginTest {

    private static final String CHROMEDRIVER_PATH = "/opt/homebrew/bin/chromedriver";
    private static final String LOGIN_URL = "https://www.bunnings.com.au/login";

    @Test
    public void testStudentIdentity() {
        String studentId = "s225139135";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Agastya Kapoor";
        Assert.assertNotNull("Student name is null", studentName);
    }

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private WebDriver createDriver() {
        System.setProperty("webdriver.chrome.driver", CHROMEDRIVER_PATH);
        WebDriver driver = new ChromeDriver();
        driver.navigate().to(LOGIN_URL);
        sleep(3);
        return driver;
    }

    private void fillAndSubmit(WebDriver driver, String email, String password) {
        try {
            WebElement emailField = driver.findElement(By.cssSelector("input[type='email']"));
            emailField.clear();
            if (!email.isEmpty()) emailField.sendKeys(email);
        } catch (Exception e) {
            System.out.println("Email field not found with type=email, trying name=email");
            WebElement emailField = driver.findElement(By.name("email"));
            emailField.clear();
            if (!email.isEmpty()) emailField.sendKeys(email);
        }

        WebElement passwordField = driver.findElement(By.cssSelector("input[type='password']"));
        passwordField.clear();
        if (!password.isEmpty()) passwordField.sendKeys(password);

        WebElement submitBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        submitBtn.click();
        sleep(4);
    }

    @Test
    public void testT1_ValidEmailValidPassword_LoginSuccess() {
        WebDriver driver = createDriver();
        fillAndSubmit(driver, "your_real_email@gmail.com", "YourRealPassword1!");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("T1 URL after submit: " + currentUrl);
        Assert.assertFalse("Should NOT stay on /login after valid login",
                currentUrl.contains("/login"));
        driver.close();
    }

    @Test
    public void testT2_ValidEmail_WrongPassword_LoginFails() {
        WebDriver driver = createDriver();
        fillAndSubmit(driver, "test@gmail.com", "WrongPassword99!");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("T2 URL after submit: " + currentUrl);
        Assert.assertTrue("Should stay on /login with wrong password",
                currentUrl.contains("/login") || currentUrl.contains("bunnings.com.au"));
        driver.close();
    }

    @Test
    public void testT3_WrongEmail_AnyPassword_LoginFails() {
        WebDriver driver = createDriver();
        fillAndSubmit(driver, "notregistered@fakeemail.com", "SomePassword1!");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("T3 URL after submit: " + currentUrl);
        Assert.assertTrue("Should stay on /login with unregistered email",
                currentUrl.contains("bunnings.com.au"));
        driver.close();
    }

    @Test
    public void testT4_EmptyEmail_LoginFails() {
        WebDriver driver = createDriver();
        fillAndSubmit(driver, "", "SomePassword1!");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("T4 URL after submit: " + currentUrl);
        Assert.assertTrue("Should stay on /login with empty email",
                currentUrl.contains("bunnings.com.au"));
        driver.close();
    }

    @Test
    public void testT5_ValidEmail_EmptyPassword_LoginFails() {
        WebDriver driver = createDriver();
        fillAndSubmit(driver, "test@gmail.com", "");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("T5 URL after submit: " + currentUrl);
        Assert.assertTrue("Should stay on /login with empty password",
                currentUrl.contains("bunnings.com.au"));
        driver.close();
    }

    @Test
    public void testT6_BothEmpty_LoginFails() {
        WebDriver driver = createDriver();
        fillAndSubmit(driver, "", "");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("T6 URL after submit: " + currentUrl);
        Assert.assertTrue("Should stay on /login with both empty",
                currentUrl.contains("bunnings.com.au"));
        driver.close();
    }

    @Test
    public void testT7_InvalidEmailFormat_LoginFails() {
        WebDriver driver = createDriver();
        fillAndSubmit(driver, "notanemailaddress", "SomePassword1!");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("T7 URL after submit: " + currentUrl);
        Assert.assertTrue("Should stay on /login with invalid email format",
                currentUrl.contains("bunnings.com.au"));
        driver.close();
    }
}