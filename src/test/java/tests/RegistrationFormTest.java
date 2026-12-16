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
        open("/automation-practice-form");
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userEmail").setValue(userEmail);
        $("#genterWrapper").$(byText(genderMale)).click();
        $("#userNumber").setValue(userNumber);
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(month);
        $(".react-datepicker__year-select").selectOption(year);
        $(".react-datepicker__day--" + day + ":not(.react-datepicker__day--outside-month)").click();
        $("#subjectsInput").click();
        $("#subjectsInput").setValue(subject).pressEnter();
        $("#hobbiesWrapper").$(byText(hobbies)).click();
        $("#uploadPicture").uploadFromClasspath(fileName);
        $("#currentAddress").setValue(currentAddress);
        $("#state input").setValue(state).pressEnter();
        $("#city input").setValue(city).pressEnter();
        $("#submit").click();

        $("#example-modal-sizes-title-lg").shouldHave(text(thanksText));
        $(".modal-body").$(byText("Student Name")).parent().shouldHave(text(fullName));
        $(".modal-body").$(byText("Student Email")).parent().shouldHave(text(userEmail));
        $(".modal-body").$(byText("Gender")).parent().shouldHave(text(genderMale));
        $(".modal-body").$(byText("Mobile")).parent().shouldHave(text(userNumber));
        $(".modal-body").$(byText("Date of Birth")).parent().shouldHave(text(dateOfBirth));
        $(".modal-body").$(byText("Subjects")).parent().shouldHave(text(subject));
        $(".modal-body").$(byText("Hobbies")).parent().shouldHave(text(hobbies));
        $(".modal-body").$(byText("Picture")).parent().shouldHave(text(fileName));
        $(".modal-body").$(byText("Address")).parent().shouldHave(text(currentAddress));
        $(".modal-body").$(byText("State and City")).parent().shouldHave(text(stateAndCity));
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
