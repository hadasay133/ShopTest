import dtoObjects.customer.CustomerDTO;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.SignInPage;
import pages.SignUpPage;
import pages.components.HeaderComponent;
import pages.components.NavigationLinks;

import java.sql.SQLException;
import java.time.LocalDate;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class EndToEndTest extends BaseTest {


    @Test
    void shouldAddProductsByCountAndSelectPaymentMethod() throws SQLException {
        LocalDate birthDate = LocalDate.of(1990, 1, 1);
        CustomerDTO customerDAO = new CustomerDTO("John", "Doe",birthDate , "IL", "12345", "1", "Main St", "Tel Aviv", "Tel Aviv", "1234567890", "ExampleFor@mgmail.com", "Qawsedrf12345678!");
        HeaderComponent headerComponent = new HeaderComponent(driver);

        SignInPage signInPage = (SignInPage) headerComponent.clickOnButton(NavigationLinks.SIGN_IN);
        SignUpPage signUpPage = signInPage.clickOnRegisterYourAccount();
        signUpPage.fillRegistrationForm(customerDAO);
        signInPage.signIn(customerDAO.getEmail(), customerDAO.getPasswordHash());
        HomePage homePage = (HomePage) headerComponent.clickOnButton(NavigationLinks.HOME);
        homePage.addProductsByCount(3);
        CartPage cartPage = (CartPage) headerComponent.clickOnButton(NavigationLinks.CART);

        cartPage.clickProceedToCheckoutTwice()
                .enterHouseNumber("42")
                .clickProceedAfterAddress()
                .selectPaymentMethodByValue("credit-card");

        assertEquals("Credit Card", cartPage.getSelectedPaymentMethodText());
    }

    @Test
    void shouldAddProductsUpToBudgetAndVerifyTotal() {
        double maxBudget = 50.0;

        HomePage homePage = new HomePage(driver);
        double expectedTotal = homePage.addProductsUpToBudget(maxBudget);

        assertTrue(expectedTotal > 0, "Expected at least one product within budget to be added");
        assertTrue(expectedTotal <= maxBudget, "Total added should not exceed budget");

        CartPage cartPage = new CartPage(driver);
        double actualCartTotal = cartPage.getCartTotal();

        assertEquals(expectedTotal, actualCartTotal, 0.01);

        cartPage.completeCheckoutUntilPayment("42", "bank-transfer");
        assertEquals("Bank Transfer", cartPage.getSelectedPaymentMethodText());
    }
}
