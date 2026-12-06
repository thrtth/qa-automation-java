package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static testData.TestData.*;

public class SimpleRegistrationFormTest extends TestBase{

    @Test
    void successfulRequiredFormTest() {
        open("/text-box");
        $("#userName").setValue(fullName);
        $("#userEmail").setValue(userEmail);
        $("#submit").click();

        $("#name").shouldHave(text(fullName));
        $("#email").shouldHave(text(userEmail));
    }

    @Test
    void emptyFormTest() {
        open("/text-box");
        $("#submit").click();

        $("#output #name").shouldNot(exist);
        $("#output #email").shouldNot(exist);
        $("#output #currentAddress").shouldNot(exist);
        $("#output #permanentAddress").shouldNot(exist);
    }
}
