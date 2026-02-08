package com.automation;

import com.automation.failure.classification.ClassificationResult;
import com.automation.failure.engine.RuleEngine;
import com.automation.failure.evidence.FailureEvidence;
import com.automation.failure.rules.FailureRule;
import com.automation.failure.rules.impl.Http5xxRule;
import com.automation.failure.rules.impl.LocatorNotFoundRule;
import com.automation.failure.rules.impl.RetryFlakyRule;
import com.automation.failure.store.FailureStore;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.List;

public class FailureAnalysisListener implements ITestListener {

    private static final RuleEngine ENGINE;

    static {
        List<FailureRule> failureRules = new java.util.ArrayList<>();
        failureRules.add(new LocatorNotFoundRule());
        failureRules.add(new Http5xxRule());
        failureRules.add(new RetryFlakyRule());
        ENGINE = new RuleEngine(failureRules);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        FailureEvidence evidence = EvidenceCollector.collect(result);
        ClassificationResult classification = ENGINE.classify(evidence);
        FailureStore.persist(classification);
    }

}