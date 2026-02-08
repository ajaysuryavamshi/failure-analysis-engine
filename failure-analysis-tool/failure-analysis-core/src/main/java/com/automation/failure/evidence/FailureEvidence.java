package com.automation.failure.evidence;

import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.Objects;

public final class FailureEvidence {

    private final String testName;
    private final Throwable throwable;
    private final String stackTrace;
    private final int retryCount;
    private final long executionTimeMs;

    public FailureEvidence(
            String testName,
            Throwable throwable,
            int retryCount,
            long executionTimeMs) {

        this.testName = testName;
        this.throwable = throwable;
        this.stackTrace = throwable != null
                ? ExceptionUtils.getStackTrace(throwable)
                : null;
        this.retryCount = retryCount;
        this.executionTimeMs = executionTimeMs;
    }

    public String getTestName() {
        return testName;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public String getStackTrace() {
        return stackTrace;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public long getExecutionTimeMs() {
        return executionTimeMs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FailureEvidence)) return false;
        FailureEvidence that = (FailureEvidence) o;
        return retryCount == that.retryCount
                && executionTimeMs == that.executionTimeMs
                && Objects.equals(testName, that.testName)
                && Objects.equals(stackTrace, that.stackTrace);
    }

    @Override
    public int hashCode() {
        return Objects.hash(testName, stackTrace, retryCount, executionTimeMs);
    }
}