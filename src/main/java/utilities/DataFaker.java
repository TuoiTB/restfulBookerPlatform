package utilities;

import com.github.javafaker.Faker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Sinh dữ liệu giả (tên, email, mật khẩu...) cho test.
 */
public class DataFaker {
    private static final String EMAIL_PREFIX = "auto";
    private static final String EMAIL_DOMAIN = "@test.com";
    private static final String PHONE_NUMBER_PREFIX = "0962065";
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private final Faker faker = new Faker();

    public String getFirstName() {
        return faker.name().firstName();
    }

    public String getLastName() {
        return faker.name().lastName();
    }

    public String getFullName() {
        return getFirstName() + " " + getLastName();
    }

    /**
     * Email không trùng, truy vết được: auto_[testName]_[yyyyMMddHHmmss]_[4 ký tự ngẫu nhiên]@test.com.
     */
    public String getUniqueEmail(String testName) {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        String randomPart = UUID.randomUUID().toString().substring(0, 4);
        return String.join("_", EMAIL_PREFIX, testName, timestamp, randomPart) + EMAIL_DOMAIN;
    }

    /**
     * Số điện thoại 11 chữ số ngẫu nhiên.
     */
    public String getPhoneNumber() {
        return PHONE_NUMBER_PREFIX + faker.number().digits(4);
    }

    /**
     * Ngày ngẫu nhiên trong khoảng 1 đến 3 năm tới, để đặt phòng ít trùng ngày người khác đã đặt.
     */
    public LocalDate getFutureDate() {
        return LocalDate.now().plusDays(faker.number().numberBetween(365, 1095));
    }

    /**
     * Đoạn văn vài câu (khoảng vài trăm ký tự).
     */
    public String getParagraph() {
        return faker.lorem().paragraph(5);
    }
}
