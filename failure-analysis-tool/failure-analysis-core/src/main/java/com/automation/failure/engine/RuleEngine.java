package com.automation.failure.engine;

import com.automation.failure.classification.ClassificationResult;
import com.automation.failure.evidence.FailureEvidence;
import com.automation.failure.rules.FailureRule;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class RuleEngine {

    private final List<FailureRule> rules;

    public RuleEngine(List<FailureRule> rules) {
        this.rules = rules.stream()
                .sorted(Comparator.comparingInt(FailureRule::priority).reversed())
                .collect(Collectors.toList());
    }

    public ClassificationResult classify(FailureEvidence evidence) {
        for (FailureRule rule : rules) {
            if (rule.matches(evidence)) {
                return ClassificationResult.from(rule, evidence);
            }
        }
        return ClassificationResult.unknown(evidence);
    }
}