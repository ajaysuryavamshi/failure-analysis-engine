package com.automation.failure.rules;

import com.automation.failure.classification.FailureClassification;
import com.automation.failure.evidence.FailureEvidence;

public interface FailureRule {

    boolean matches(FailureEvidence evidence);

    FailureClassification classify();

    RuleExplanation explain();

    int priority();
}