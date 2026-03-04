package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LearnerJourneyPage {

    WebDriver driver;
    WebDriverWait wait;

    public LearnerJourneyPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    String uniqueEmail;
    // Navigation
    By registerLink = By.cssSelector("a[data-test='register-link']");
    By signInLink = By.cssSelector("a[data-test='nav-sign-in']");
    By categories = By.cssSelector("a[data-test='nav-categories']");
    By handTools = By.cssSelector("a[data-test='nav-hand-tools']");

    // Registration/Login
    By firstName = By.id("first_name");
    By lastName = By.id("last_name");
    By dateOfBirth = By.id("dob");
    By address = By.id("address");
    By postcode = By.id("postcode");
    By city = By.id("city");
    By state = By.id("state");
    By countryDropdown = By.id("country");
    By email = By.id("email");
    By phone = By.id("phone");
    By password = By.xpath("//input[@id='password']");
    By submitBtn = By.cssSelector("button[type='submit']");

    // Product
    By firstProduct = By.xpath("(//h5[@class='card-title'])[1]");
    By addToCartBtn = By.id("btn-add-to-cart");

    // Cart
    By cartIcon = By.cssSelector("a[aria-label='cart']");
    By proceedFromCartBtn = By.cssSelector("aw-wizard-step[steptitle='Cart'] button");
    By proceedFromAddressBtn = By.cssSelector("aw-wizard-step[steptitle='Address'] button");

    // Payment
    By paymentDropdown = By.id("payment-method");
    By accountName = By.id("account-name");
    By accountNumber = By.id("account-number");
    By confirmPaymentBtn = By.cssSelector("button[data-test='finish']");
    By paymentSuccessMessage = By.xpath("//*[contains(text(),'Payment was successful')]");

    public void clickSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInLink)).click();
    }

    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    public String registerUser(){

         uniqueEmail = "teja" + System.currentTimeMillis() + "@mail.com";

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("Teja");
        driver.findElement(lastName).sendKeys("QA");
        driver.findElement(dateOfBirth).sendKeys("2000-12-03");
        driver.findElement(address).sendKeys("Rajahmundry Street");
        driver.findElement(city).sendKeys("Rajahmundry");
        driver.findElement(state).sendKeys("AP");
        driver.findElement(postcode).sendKeys("533101");
        driver.findElement(phone).sendKeys("9876543210");

        selectCountry("India");

        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(uniqueEmail);

        wait.until(ExpectedConditions.visibilityOfElementLocated(password));
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys("Test@12345678");
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();

        return uniqueEmail;
    }

    public void selectCountry(String countryName) {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(countryDropdown));
        Select select = new Select(dropdown);
        select.selectByVisibleText(countryName);
    }

    public void login(String userEmail) {

        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='email']"))
        );

        emailField.clear();
        emailField.sendKeys(userEmail);

        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='password']"))
        );

        passwordField.clear();
        passwordField.sendKeys("Test@12345678");

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']"))
        );

        loginBtn.click();
    }

    public void openHandToolsCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(categories)).click();
        wait.until(ExpectedConditions.elementToBeClickable(handTools)).click();
    }

    public void openFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
    }

    public void addToCartBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public void proceedFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedFromCartBtn)).click();
    }

    public void fillAddressDetails() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(address)).clear();
        driver.findElement(address).sendKeys("Rajahmundry Street");
        driver.findElement(city).clear();
        driver.findElement(city).sendKeys("Rajahmundry");
        driver.findElement(state).clear();
        driver.findElement(state).sendKeys("AP");
        driver.findElement(postcode).clear();
        driver.findElement(postcode).sendKeys("533101");
        selectCountry("India");
    }

    public void proceedFromAddress() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedFromAddressBtn)).click();
    }

    public void selectPaymentMethod(String method) {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentDropdown));
        Select select = new Select(dropdown);
        select.selectByVisibleText(method);
    }

    public void enterPaymentDetails(String name, String number) {
        driver.findElement(accountName).sendKeys(name);
        driver.findElement(accountNumber).sendKeys(number);
    }

    public void confirmPayment() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmPaymentBtn)).click();
    }

    public String getPaymentSuccessMessage() {
        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(paymentSuccessMessage))
                .getText();
    }
}