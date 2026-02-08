package com.automation.failure.rules.impl;

import com.automation.failure.classification.FailureClassification;
import com.automation.failure.evidence.FailureEvidence;
import com.automation.failure.rules.FailureRule;
import com.automation.failure.rules.RuleExplanation;
import org.openqa.selenium.NoSuchElementException;

public class LocatorNotFoundRule implements FailureRule {

    @Override
    public boolean matches(FailureEvidence e) {
        return e.getThrowable() instanceof NoSuchElementException;
    }

    @Override
    public FailureClassification classify() {
        return FailureClassification.SCRIPT_LOCATOR_NOT_FOUND;
    }

    @Override
    public RuleExplanation explain() {
        return new RuleExplanation(
                "Element not found by WebDriver",
                "NoSuchElementException encountered"
        );
    }

    @Override
    public int priority() {
        return 100;
    }
}