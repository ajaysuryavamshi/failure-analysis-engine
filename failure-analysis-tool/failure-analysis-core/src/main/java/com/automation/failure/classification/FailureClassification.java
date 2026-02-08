package com.automation.failure.classification;

public enum FailureClassification {

    SCRIPT_LOCATOR_NOT_FOUND(FailureDomain.SCRIPT),
    SCRIPT_ASSERTION_FAILURE(FailureDomain.SCRIPT),

    APPLICATION_HTTP_5XX(FailureDomain.APPLICATION),

    FLAKY_NON_DETERMINISTIC(FailureDomain.FLAKY),

    UNKNOWN(FailureDomain.UNKNOWN);

    private final FailureDomain domain;

    FailureClassification(FailureDomain domain) {
        this.domain = domain;
    }

    public FailureDomain getDomain() {
        return domain;
    }
}