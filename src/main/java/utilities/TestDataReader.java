package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Đọc dữ liệu test dùng chung từ file testdata.properties (src/test/resources).
 */
public final class TestDataReader {
    private static final String TEST_DATA_FILE = "testdata.properties";
    private static final Properties PROPERTIES = loadProperties();

    private TestDataReader() {
    }

    /**
     * Trả về giá trị của key. Ném lỗi nếu key không có hoặc để trống, để test fail rõ lý do.
     */
    public static String getValue(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Test data '" + key + "' is missing or empty in " + TEST_DATA_FILE);
        }
        return value.trim();
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = TestDataReader.class.getClassLoader().getResourceAsStream(TEST_DATA_FILE)) {
            if (input == null) {
                throw new IllegalStateException("Cannot find " + TEST_DATA_FILE + " on classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + TEST_DATA_FILE, e);
        }
        return properties;
    }
}
