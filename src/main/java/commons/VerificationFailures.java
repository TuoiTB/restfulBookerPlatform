package commons;

import org.testng.ITestResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Lưu các lỗi soft assert (verifyXxx) theo từng test, để {@link MethodListener} đánh FAIL sau khi test chạy xong.
 * An toàn khi nhiều luồng ghi cùng lúc (chạy song song).
 */
public final class VerificationFailures {
    private static final VerificationFailures INSTANCE = new VerificationFailures();

    private final Map<ITestResult, List<Throwable>> failures = new ConcurrentHashMap<>();

    private VerificationFailures() {
    }

    public static VerificationFailures getFailures() {
        return INSTANCE;
    }

    /**
     * Bản sao danh sách lỗi của test, rỗng nếu chưa có lỗi.
     */
    public List<Throwable> getFailuresForTest(ITestResult result) {
        List<Throwable> exceptions = failures.get(result);
        if (exceptions == null) {
            return new ArrayList<>();
        }
        synchronized (exceptions) {
            return new ArrayList<>(exceptions);
        }
    }

    public void addFailureForTest(ITestResult result, Throwable throwable) {
        failures.computeIfAbsent(result, key -> Collections.synchronizedList(new ArrayList<>())).add(throwable);
    }
}
