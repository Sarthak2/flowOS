package io.flowos.personalisation;

import org.springframework.stereotype.Component;

/**
 * Validates AI-generated message quality before dispatch.
 * Checks: message length, no placeholder leakage, no PII exposure, spam score.
 */
@Component
public class QualityGuard {

    private static final int MAX_SMS_LENGTH = 160;
    private static final int MAX_EMAIL_SUBJECT_LENGTH = 78;

    /**
     * Validate a generated message body.
     *
     * @return ValidationResult with pass/fail and list of violations
     */
    public ValidationResult validate(String messageBody, String channelType) {
        // Stub — Session 6: full quality checks
        if (messageBody == null || messageBody.isBlank()) {
            return ValidationResult.fail("Message body is empty");
        }
        if ("sms".equalsIgnoreCase(channelType) && messageBody.length() > MAX_SMS_LENGTH) {
            return ValidationResult.fail("SMS message exceeds 160 characters");
        }
        return ValidationResult.pass();
    }

    public record ValidationResult(boolean valid, String reason) {
        public static ValidationResult pass() {
            return new ValidationResult(true, null);
        }
        public static ValidationResult fail(String reason) {
            return new ValidationResult(false, reason);
        }
    }
}
