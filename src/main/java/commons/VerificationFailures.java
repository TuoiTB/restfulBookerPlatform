package commons;

import org.testng.ITestResult;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Lưu các lỗi soft assert (verifyXxx) theo từng test, để {@link MethodListener} đánh FAIL sau khi test chạy xong.
 */
public class VerificationFailures extends HashMap<ITestResult, List<Throwable>> {
    private static final long serialVersionUID = 1L;
    private static VerificationFailures failures;

    private VerificationFailures() {
    }

    public static VerificationFailures getFailures() {
        if (failures == null) {
            failures = new VerificationFailures();
        }
        return failures;
    }

    public List<Throwable> getFailuresForTest(ITestResult result) {
        List<Throwable> exceptions = get(result);
        return exceptions == null ? new ArrayList<>() : exceptions;
    }

    public void addFailureForTest(ITestResult result, Throwable throwable) {
        List<Throwable> exceptions = getFailuresForTest(result);
        exceptions.add(throwable);
        put(result, exceptions);
    }
}
