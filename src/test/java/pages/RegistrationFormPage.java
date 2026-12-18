package pages;

import com.codeborne.selenide.SelenideElement;
import pages.components.CalendarComponent;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static testData.TestData.*;

public class RegistrationFormPage {
    CalendarComponent calendar = new CalendarComponent();

    private final SelenideElement firstNameInput = $("#firstName");
    private final SelenideElement lastNameInput = $("#lastName");
    private final SelenideElement emailInput = $("#userEmail");
    private final SelenideElement genderContainer = $("#genterWrapper");
    private final SelenideElement userNumberInput = $("#userNumber");
    private final SelenideElement dateOfBirthInput = $("#dateOfBirthInput");
    private final SelenideElement subjectsInput = $("#subjectsInput");
    private final SelenideElement hobbiesInput = $("#hobbiesWrapper");
    private final SelenideElement pictureUpload = $("#uploadPicture");
    private final SelenideElement currentAddress = $("#currentAddress");
    private final SelenideElement stateInput = $("#state input");
    private final SelenideElement cityInput = $("#city input");
    private final SelenideElement submitButton = $("#submit");
    private final SelenideElement title = $("#example-modal-sizes-title-lg");
    private final SelenideElement resultContainer = $(".modal-body");
    private final SelenideElement resultModal = $(".modal-content");

    public RegistrationFormPage openPage() {
        open("/automation-practice-form");
        return this;
    }

    public RegistrationFormPage enterFirstName(String firstName) {
        firstNameInput.setValue(firstName);
        return this;
    }

    public RegistrationFormPage enterLastName(String lastName) {
        lastNameInput.setValue(lastName);
        return this;
    }

    public RegistrationFormPage enterEmail(String email) {
        emailInput.setValue(email);
        return this;
    }

    public RegistrationFormPage setGender(String gender) {
        genderContainer.$(byText(gender)).click();
        return this;
    }

    public RegistrationFormPage enterUserNumber(String userNumber) {
        userNumberInput.setValue(userNumber);
        return this;
    }

    public RegistrationFormPage setDateOfBirth(String day, String month, String year) {
        dateOfBirthInput.click();
        calendar.setDate(day, month, year);
        return this;
    }

    public RegistrationFormPage setSubjects(String subject) {
        subjectsInput.click();
        subjectsInput.setValue(subject).pressEnter();
        return this;
    }

    public RegistrationFormPage setHobbies(String hobbies) {
        hobbiesInput.$(byText(hobbies)).click();
        return this;
    }

    public RegistrationFormPage uploadPicture(String fileName) {
        pictureUpload.uploadFromClasspath(fileName);
        return this;
    }

    public RegistrationFormPage setCurrentAddress(String address) {
        currentAddress.setValue(address);
        return this;
    }

    public RegistrationFormPage setState(String state) {
        stateInput.setValue(state).pressEnter();
        return this;
    }

    public RegistrationFormPage setCity(String city) {
        cityInput.setValue(city).pressEnter();
        return this;
    }

    public RegistrationFormPage submitForm() {
        submitButton.click();
        return this;
    }

    public RegistrationFormPage checkTitleText(String text) {
        title.shouldHave(text(text));
        return this;
    }

    public RegistrationFormPage checkResult(String key, String value) {
        resultContainer.$(byText(key)).parent().shouldHave(text(value));
        return this;
    }

    public RegistrationFormPage resultModalNotExist() {
        resultModal.shouldNot(exist);
        return this;
    }

    public RegistrationFormPage textNotVisible(String text) {
        $(byText(text)).shouldNotBe(visible);
        return this;
    }

}
