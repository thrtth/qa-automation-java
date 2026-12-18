package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static testData.TestData.*;

public class RegistrationFormTest extends TestBase {

    @Test
    void successfulFillFormTest() {
        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterEmail(userEmail)
                .setGender(genderMale)
                .enterUserNumber(userNumber)
                .setDateOfBirth(day, month, year)
                .setSubjects(subject)
                .setHobbies(hobbies)
                .uploadPicture(fileName)
                .setCurrentAddress(currentAddress)
                .setState(state)
                .setCity(city)
                .submitForm()
                .checkTitleText(thanksText)
                .checkResult("Student Name", fullName)
                .checkResult("Student Email", userEmail)
                .checkResult("Gender", genderMale)
                .checkResult("Mobile", userNumber)
                .checkResult("Date of Birth", dateOfBirth)
                .checkResult("Subjects", subject)
                .checkResult("Hobbies", hobbies)
                .checkResult("Picture", fileName)
                .checkResult("Address", currentAddress)
                .checkResult("State and City", stateAndCity);
    }

    @Test
    void onlyFillRequiredFieldsTest() {
        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .setGender(genderMale)
                .enterUserNumber(userNumber)
                .submitForm()
                .checkTitleText(thanksText)
                .checkResult("Student Name", fullName)
                .checkResult("Gender", genderMale)
                .checkResult("Mobile", userNumber);
    }

    @Test
    void emptyFormSubmitTest() {
        registrationFormPage.openPage()
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(thanksText);

    }

    @Test
    void firstNameMissingTest() {
        registrationFormPage.openPage()
                .enterLastName(lastName)
                .setGender(genderMale)
                .enterUserNumber(userNumber)
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(thanksText);
    }

    @Test
    void lastNameMissingTest() {
        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .setGender(genderMale)
                .enterUserNumber(userNumber)
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(thanksText);
    }

    @Test
    void incorrectMobileNumberTest() {
        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .setGender(genderMale)
                .enterUserNumber(incorrectNumber)
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(thanksText);
    }
}
