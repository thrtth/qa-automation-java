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
        open("/automation-practice-form");
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText(genderMale)).click();
        $("#userNumber").setValue(userNumber).pressEnter();

        $("#example-modal-sizes-title-lg").shouldHave(text(thanksText));
        $(".modal-body").$(byText("Student Name")).parent().shouldHave(text(fullName));
        $(".modal-body").$(byText("Gender")).parent().shouldHave(text(genderMale));
        $(".modal-body").$(byText("Mobile")).parent().shouldHave(text(userNumber));
    }

    @Test
    void emptyFormSubmitTest() {
        open("/automation-practice-form");
        $("#submit").click();

        $(".modal-content").shouldNot(exist);
        $(byText(thanksText)).shouldNotBe(visible);
    }

    @Test
    void firstNameMissingTest() {
        open("/automation-practice-form");
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText(genderMale)).click();
        $("#userNumber").setValue(userNumber).pressEnter();

        $(".modal-content").shouldNot(exist);
        $(byText(thanksText)).shouldNotBe(visible);
    }

    @Test
    void lastNameMissingTest() {
        open("/automation-practice-form");
        $("#firstName").setValue(firstName);
        $("#genterWrapper").$(byText(genderMale)).click();
        $("#userNumber").setValue(userNumber).pressEnter();

        $(".modal-content").shouldNot(exist);
        $(byText(thanksText)).shouldNotBe(visible);
    }

    @Test
    void incorrectMobileNumberTest() {
        open("/automation-practice-form");
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText(genderMale)).click();
        $("#userNumber").setValue(incorrectNumber).pressEnter();

        $(".modal-content").shouldNot(exist);
        $(byText(thanksText)).shouldNotBe(visible);
    }
}
