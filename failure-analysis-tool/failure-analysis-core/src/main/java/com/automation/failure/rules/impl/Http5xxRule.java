package com.automation.failure.rules.impl;

import com.automation.failure.classification.FailureClassification;
import com.automation.failure.evidence.FailureEvidence;
import com.automation.failure.rules.FailureRule;
import com.automation.failure.rules.RuleExplanation;

public class Http5xxRule implements FailureRule {

    @Override
    public boolean matches(FailureEvidence e) {
        return e.getStackTrace() != null && e.getStackTrace().contains("HTTP 5");
    }

    @Override
    public FailureClassification classify() {
        return FailureClassification.APPLICATION_HTTP_5XX;
    }

    @Override
    public RuleExplanation explain() {
        return new RuleExplanation(
                "Server-side failure",
                "HTTP 5xx detected in failure trace"
        );
    }

    @Override
    public int priority() {
        return 80;
    }
}