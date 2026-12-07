package commons;

/**
 * Các môi trường chạy test và URL trang chủ của từng môi trường. Môi trường chưa có URL thì để chuỗi rỗng.
 */
public enum ServerList {
    DEV(""),
    TEST("https://automationintesting.online"),
    STAGING(""),
    LIVE("");

    private final String url;

    ServerList(String url) {
        this.url = url;
    }

    public String getUrl() {
        if (url.isEmpty()) {
            throw new IllegalStateException("No URL configured for server: " + name());
        }
        return url;
    }
}
