package com.automation.failure.rules.impl;

import com.automation.failure.classification.FailureClassification;
import com.automation.failure.evidence.FailureEvidence;
import com.automation.failure.rules.FailureRule;
import com.automation.failure.rules.RuleExplanation;
import org.testng.Assert;

public class AssertionFailureRule implements FailureRule {

    @Override
    public boolean matches(FailureEvidence e) {
        return e.getThrowable() instanceof AssertionError;
    }

    @Override
    public FailureClassification classify() {
        return FailureClassification.SCRIPT_ASSERTION_FAILURE;
    }

    @Override
    public RuleExplanation explain() {
        return new RuleExplanation(
                "Assertion mismatch",
                "Expected and actual values differ"
        );
    }

    @Override
    public int priority() {
        return 90;
    }
}