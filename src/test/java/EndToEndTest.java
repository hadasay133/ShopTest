import dtoObjects.customer.CustomerDTO;
import org.testng.annotations.Test;
import pages.*;
import pages.components.HeaderComponent;
import pages.components.NavigationLinks;

import java.sql.SQLException;
import java.time.LocalDate;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class EndToEndTest extends BaseTest {


    @Test
    void SignIn() {
        LocalDate birthDate = LocalDate.of(1990, 1, 1);
        CustomerDTO customerDAO = new CustomerDTO("LEV", "DOLI", birthDate, "IL", "12345", "1", "Main St", "Tel Aviv", "Tel Aviv", "1234567890", "Lev@mgmail.com", "Qawsedrf12345678!");
        HeaderComponent headerComponent = new HeaderComponent(driver);

        SignInPage signInPage = (SignInPage) headerComponent.clickOnButton(NavigationLinks.SIGN_IN);
        SignUpPage signUpPage = signInPage.clickOnRegisterYourAccount();
        signUpPage.fillRegistrationForm(customerDAO);
        MyAccount myAccount = signInPage.signIn(customerDAO.getEmail(), customerDAO.getPasswordHash());
        assertEquals(myAccount.getNameText(), customerDAO.getFirstName() + " " + customerDAO.getLastName(), "User name should match after sign in");
    }


}
