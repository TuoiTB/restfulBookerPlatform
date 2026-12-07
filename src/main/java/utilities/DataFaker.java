package utilities;

import com.github.javafaker.Faker;

/**
 * Sinh dữ liệu giả (tên, email, mật khẩu...) cho test.
 */
public class DataFaker {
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
     * Đoạn văn vài câu (khoảng vài trăm ký tự).
     */
    public String getParagraph() {
        return faker.lorem().paragraph(5);
    }
}
