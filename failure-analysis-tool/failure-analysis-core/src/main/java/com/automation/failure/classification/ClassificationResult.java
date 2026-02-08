package com.automation.failure.classification;

import com.automation.failure.evidence.FailureEvidence;
import com.automation.failure.rules.FailureRule;
import com.automation.failure.rules.RuleExplanation;

import java.time.Instant;

public final class ClassificationResult {

    private final String testName;
    private final FailureClassification classification;
    private final String ruleName;
    private final RuleExplanation explanation;
    private final Instant timestamp;

    public ClassificationResult(
            String testName,
            FailureClassification classification,
            String ruleName,
            RuleExplanation explanation,
            Instant timestamp) {

        this.testName = testName;
        this.classification = classification;
        this.ruleName = ruleName;
        this.explanation = explanation;
        this.timestamp = timestamp;
    }

    public String getTestName() { return testName; }
    public FailureClassification getClassification() { return classification; }
    public String getRuleName() { return ruleName; }
    public RuleExplanation getExplanation() { return explanation; }
    public Instant getTimestamp() { return timestamp; }

    public static ClassificationResult from(FailureRule rule, FailureEvidence evidence) {
        return new ClassificationResult(
                evidence.getTestName(),
                rule.classify(),
                rule.getClass().getSimpleName(),
                rule.explain(),
                Instant.now()
        );
    }

    public static ClassificationResult unknown(FailureEvidence evidence) {
        return new ClassificationResult(
                evidence.getTestName(),
                FailureClassification.UNKNOWN,
                "NO_RULE_MATCH",
                new RuleExplanation("No rule matched", "Manual investigation required"),
                Instant.now()
        );
    }
}