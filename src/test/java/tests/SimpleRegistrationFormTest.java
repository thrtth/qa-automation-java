package tests;

import org.junit.jupiter.api.Test;
import testData.TestData;

public class SimpleRegistrationFormTest extends TestBase{

    @Test
    void successfulRequiredFormTest() {
        String firstName = TestData.getFirstName();
        String lastName = TestData.getLastName();
        String fullName = firstName + " " + lastName;
        String userEmail = TestData.getEmail();

        textBoxPage.openPage()
                .typeUserName(fullName)
                .typeUserEmail(userEmail)
                .submitForm()
                .checkField("name", fullName)
                .checkField("email", userEmail);
    }

    @Test
    void emptyFormTest() {
        textBoxPage.openPage()
                .submitForm()
                .checkFieldNotExist("name")
                .checkFieldNotExist("email")
                .checkFieldNotExist("currentAddress")
                .checkFieldNotExist("permanentAddress");
    }
}
