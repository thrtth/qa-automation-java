package tests;

import com.codeborne.selenide.CollectionCondition;
import testData.RadioButton;
import testData.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ParameterizedTests extends TestBase {

    @DisplayName("Проверка поиска в таблице")
    @ParameterizedTest(name = "Для имени {0} в таблице должен быть один элемент")
    @ValueSource(strings = {
            "Cierra",
            "Alden",
            "Kierra"
    })
    void searchWebTables(String name) {
        open("/webtables");
        $("#searchBox").setValue(name);
        $$("table tbody tr").shouldBe(CollectionCondition.size(1));
    }

    @DisplayName("Проверка результата переключения Radio Button")
    @ParameterizedTest
    @EnumSource(RadioButton.class)
    void radioButtonsResultText(RadioButton radioButton) {
        open("/radio-button");
        $(byText(radioButton.button)).click();
        $(".text-success").shouldHave(text(radioButton.button));
    }

    @DisplayName("Проверка отправки заполненных полей Text Box")
    @ParameterizedTest(name = "Для имени {0} должна быть почта {1}")
    @CsvFileSource(resources = "/textBoxData.csv")
    void textBoxSubmit(String fullName, String email) {
        open("/text-box");
        $("#userName").setValue(fullName);
        $("#userEmail").setValue(email);
        $("#submit").click();
        $("#name").shouldHave(text(fullName));
        $("#email").shouldHave(text(email));
    }

    @DisplayName("Проверка заполнения формы только обязательными полями")
    @ParameterizedTest
    @MethodSource("student")
    void onlyFillRequiredFields(Student student, String fullName) {
        open("/automation-practice-form");
        $("#firstName").setValue(student.getFirstName());
        $("#lastName").setValue(student.getLastName());
        $("#genterWrapper").$(byText(student.getGender())).click();
        $("#userNumber").setValue(student.getPhoneNumber()).pressEnter();

        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
        $(".modal-body").$(byText("Student Name")).parent().shouldHave(text(fullName));
        $(".modal-body").$(byText("Gender")).parent().shouldHave(text(student.getGender()));
        $(".modal-body").$(byText("Mobile")).parent().shouldHave(text(student.getPhoneNumber()));
    }

    static Stream<Arguments> student() {
        return Stream.of(
                Arguments.of(new Student(
                        "Nick",
                        "Testov",
                        "Male",
                        "1234567890"
                        ),
                        "Nick Testov"),
                Arguments.of(new Student(
                        "Ivan",
                        "Ivanov",
                        "Male",
                        "9087654321"
                ),
                        "Ivan Ivanov"),
                Arguments.of(new Student(
                        "Olga",
                        "Petrova",
                        "Female",
                        "4637284736"
                ),
                        "Olga Petrova")
        );
    }

}
