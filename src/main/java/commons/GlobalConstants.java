package commons;

import java.io.File;

/**
 * Thông tin dùng chung cho framework: timeout, đường dẫn thư mục, thông tin hệ thống.
 */
public final class GlobalConstants {
    public static final long SHORT_TIMEOUT = 5;
    public static final long LONG_TIMEOUT = 30;
    public static final String OS_NAME = System.getProperty("os.name");
    public static final String RELATIVE_PROJECT_PATH = System.getProperty("user.dir");
    public static final String UPLOAD_PATH = RELATIVE_PROJECT_PATH + File.separator + "uploadFiles" + File.separator;
    public static final String DATA_PATH = RELATIVE_PROJECT_PATH + File.separator + "dataTest" + File.separator;
    public static final String DOWNLOAD_PATH = RELATIVE_PROJECT_PATH + File.separator + "downloadFiles" + File.separator;
    public static final String JAVA_VERSION = System.getProperty("java.version");

    private GlobalConstants() {
    }
}
