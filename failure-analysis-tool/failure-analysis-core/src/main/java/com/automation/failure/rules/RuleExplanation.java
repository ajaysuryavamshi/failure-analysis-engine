package com.automation.failure.rules;

import java.util.Objects;

public final class RuleExplanation {

    private final String reason;
    private final String details;

    public RuleExplanation(String reason, String details) {
        this.reason = reason;
        this.details = details;
    }

    public String getReason() {
        return reason;
    }

    public String getDetails() {
        return details;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RuleExplanation)) return false;
        RuleExplanation that = (RuleExplanation) o;
        return Objects.equals(reason, that.reason)
                && Objects.equals(details, that.details);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reason, details);
    }

    @Override
    public String toString() {
        return "RuleExplanation{" +
                "reason='" + reason + '\'' +
                ", details='" + details + '\'' +
                '}';
    }
}