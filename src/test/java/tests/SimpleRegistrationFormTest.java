package tests;

import org.junit.jupiter.api.Test;

import static testData.TestData.*;

public class SimpleRegistrationFormTest extends TestBase{

    @Test
    void successfulRequiredFormTest() {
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
