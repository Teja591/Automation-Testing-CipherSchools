package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LearnerJourneyPage;

import java.time.Duration;

public class LearnerJourneyTest extends BaseTest {

    @Test(priority = 585)
    public void completeEndToEndAutomation(){


        LearnerJourneyPage page = new LearnerJourneyPage(driver, wait);

        page.clickSignIn();
        page.clickRegister();

        String email = page.registerUser();

        page.clickSignIn();
        page.login(email);

        page.openHandToolsCategory();
        page.openFirstProduct();
        page.addToCartBtn();
        page.openCart();
        page.proceedFromCart();
//        page.login(email);
        page.fillAddressDetails();
        page.proceedFromAddress();

        page.selectPaymentMethod("Bank Transfer");
        page.enterPaymentDetails("Teja", "123456789");
        page.confirmPayment();

        String successMessage = page.getPaymentSuccessMessage();

        Assert.assertTrue(successMessage.contains("successful"),
                "Payment was NOT successful!");
    }
}