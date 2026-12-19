package testData;

import net.datafaker.Faker;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class TestData {
    public static String thanksText = "Thanks for submitting the form";
    public static String fileName = "bug.png";

    private static final Faker faker = new Faker();

    public static String getFirstName() {
        return faker.name().firstName();
    }

    public static String getLastName() {
        return faker.name().lastName();
    }

    public static String getEmail() {
        return faker.internet().emailAddress();
    }

    public static String getGender() {
        return faker.selection().oneOf("Male", "Female", "Other");
    }

    public static String getUserNumber(int count) {
        return faker.number().digits(count);
    }

    public static String[] getBirthday() {
        LocalDate date = faker.timeAndDate().birthday(18, 35);
        String day = String.format("%02d", date.getDayOfMonth());
        String month = String.valueOf(date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
        String year = String.valueOf(date.getYear());
        return new String[]{day, month, year};
    }

    public static String getSubject() {
        return faker.selection().oneOf(
                "Physics",
                "Chemistry",
                "Computer Science",
                "Commerce",
                "Accounting",
                "Economics",
                "Social Studies",
                "Civics",
                "Maths",
                "Arts",
                "Biology",
                "English",
                "History",
                "Hindi"
        );
    }

    public static String getHobbies() {
        return faker.selection().oneOf("Sports", "Reading", "Music");
    }

    public static String getCurrentAddress() {
        return faker.address().fullAddress();
    }

    private static final Map<String, List<String>> stateAndCity = Map.of(
            "NCR", List.of("Delhi", "Gurgaon", "Noida"),
            "Uttar Pradesh", List.of("Agra", "Lucknow", "Merrut"),
            "Haryana", List.of("Karnal", "Panipat"),
            "Rajasthan", List.of("Jaipur", "Jaiselmer")
    );

    public static String getState() {
        return faker.selection().oneOf(stateAndCity.keySet());
    }

    public static String getCity(String state) {
        return faker.selection().oneOf(stateAndCity.get(state));
    }
}
