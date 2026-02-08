package com.automation.failure.store;

import com.automation.failure.classification.ClassificationResult;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class FailureStore {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static void persist(ClassificationResult result) {
        try {
            File out = new File("failure-analysis/" + result.testName() + ".json");
            out.getParentFile().mkdirs();
            MAPPER.writerWithDefaultPrettyPrinter().writeValue(out, result);
        } catch (Exception e) {
            throw new RuntimeException("Failed to persist failure analysis", e);
        }
    }
}