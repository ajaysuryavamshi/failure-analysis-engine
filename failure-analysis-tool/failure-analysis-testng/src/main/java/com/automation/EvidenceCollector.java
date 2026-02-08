package com.automation;

import com.automation.failure.evidence.FailureEvidence;
import org.testng.ITestResult;

public final class EvidenceCollector {

    public static FailureEvidence collect(ITestResult result) {
        return new FailureEvidence(
                result.getMethod().getQualifiedName(),
                result.getThrowable(),
                result.getEndMillis() - result.getStartMillis(),
                result.getMethod().getCurrentInvocationCount()
        );
    }
}