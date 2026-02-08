package com.automation.failure.rules.impl;

import com.automation.failure.classification.FailureClassification;
import com.automation.failure.evidence.FailureEvidence;
import com.automation.failure.rules.FailureRule;
import com.automation.failure.rules.RuleExplanation;

public class RetryFlakyRule implements FailureRule {

    @Override
    public boolean matches(FailureEvidence e) {
        return e.getRetryCount() > 0;
    }

    @Override
    public FailureClassification classify() {
        return FailureClassification.FLAKY_NON_DETERMINISTIC;
    }

    @Override
    public RuleExplanation explain() {
        return new RuleExplanation(
                "Failure resolved after retry",
                "Non-deterministic behavior observed"
        );
    }

    @Override
    public int priority() {
        return 10;
    }
}