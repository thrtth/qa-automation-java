package tests;

import org.junit.jupiter.api.Test;
import testData.TestData;

public class RegistrationFormTest extends TestBase {

    @Test
    void successfulFillFormTest() {
        String firstName = TestData.getFirstName();
        String lastName = TestData.getLastName();
        String fullName = firstName + " " + lastName;
        String userEmail = TestData.getEmail();
        String gender = TestData.getGender();
        String userNumber = TestData.getUserNumber(10);
        String[] birthday = TestData.getBirthday();
        String day = birthday[0];
        String month = birthday[1];
        String year = birthday[2];
        String dateOfBirth = day + " " + month + "," + year;
        String subject = TestData.getSubject();
        String hobbies = TestData.getHobbies();
        String currentAddress = TestData.getCurrentAddress();
        String state = TestData.getState();
        String city = TestData.getCity(state);
        String stateAndCity = state + " " + city;

        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterEmail(userEmail)
                .setGender(gender)
                .enterUserNumber(userNumber)
                .setDateOfBirth(day, month, year)
                .setSubjects(subject)
                .setHobbies(hobbies)
                .uploadPicture(TestData.fileName)
                .setCurrentAddress(currentAddress)
                .setState(state)
                .setCity(city)
                .submitForm()
                .checkTitleText(TestData.thanksText)
                .checkResult("Student Name", fullName)
                .checkResult("Student Email", userEmail)
                .checkResult("Gender", gender)
                .checkResult("Mobile", userNumber)
                .checkResult("Date of Birth", dateOfBirth)
                .checkResult("Subjects", subject)
                .checkResult("Hobbies", hobbies)
                .checkResult("Picture", TestData.fileName)
                .checkResult("Address", currentAddress)
                .checkResult("State and City", stateAndCity);
    }

    @Test
    void onlyFillRequiredFieldsTest() {
        String firstName = TestData.getFirstName();
        String lastName = TestData.getLastName();
        String gender = TestData.getGender();
        String fullName = firstName + " " + lastName;
        String userNumber = TestData.getUserNumber(10);

        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .setGender(gender)
                .enterUserNumber(userNumber)
                .submitForm()
                .checkTitleText(TestData.thanksText)
                .checkResult("Student Name", fullName)
                .checkResult("Gender", gender)
                .checkResult("Mobile", userNumber);
    }

    @Test
    void emptyFormSubmitTest() {
        registrationFormPage.openPage()
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(TestData.thanksText);

    }

    @Test
    void firstNameMissingTest() {
        String lastName = TestData.getLastName();
        String gender = TestData.getGender();
        String userNumber = TestData.getUserNumber(10);

        registrationFormPage.openPage()
                .enterLastName(lastName)
                .setGender(gender)
                .enterUserNumber(userNumber)
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(TestData.thanksText);
    }

    @Test
    void lastNameMissingTest() {
        String firstName = TestData.getFirstName();
        String gender = TestData.getGender();
        String userNumber = TestData.getUserNumber(10);

        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .setGender(gender)
                .enterUserNumber(userNumber)
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(TestData.thanksText);
    }

    @Test
    void incorrectMobileNumberTest() {
        String firstName = TestData.getFirstName();
        String lastName = TestData.getLastName();
        String gender = TestData.getGender();
        String incorrectNumber = TestData.getUserNumber(7);

        registrationFormPage.openPage()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .setGender(gender)
                .enterUserNumber(incorrectNumber)
                .submitForm()
                .resultModalNotExist()
                .textNotVisible(TestData.thanksText);
    }
}
