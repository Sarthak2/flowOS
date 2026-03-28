package io.flowos.template;

import io.flowos.shared.workflow.TriggerDefinition;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;

/**
 * Evaluates whether a workflow trigger condition is met for an incoming event.
 * Supports trigger types: webhook, schedule, manual.
 */
@Component
public class TriggerEvaluator {

    /**
     * Determine if the given event payload satisfies the trigger definition.
     *
     * @param trigger    the trigger configuration from the template
     * @param eventPayload incoming event data (webhook body, schedule metadata, etc.)
     * @return true if the trigger condition is satisfied
     */
    public boolean evaluate(TriggerDefinition trigger, Map<String, Object> eventPayload) {
        // Stub — Session 8: evaluate trigger.type, trigger.event, trigger.conditions
        if (trigger == null) return false;
        return switch (trigger.type()) {
            case "webhook" -> evaluateWebhookTrigger(trigger, eventPayload);
            case "schedule" -> evaluateScheduleTrigger(trigger, eventPayload);
            case "manual" -> true;
            default -> false;
        };
    }

    private boolean evaluateWebhookTrigger(TriggerDefinition trigger, Map<String, Object> eventPayload) {
        // Stub — Session 9: match trigger.event against eventPayload.eventType
        return true;
    }

    private boolean evaluateScheduleTrigger(TriggerDefinition trigger, Map<String, Object> eventPayload) {
        // Stub — Session 8: check cron expression or interval
        return true;
    }

    /**
     * Compute the next fire time for a scheduled trigger.
     *
     * @param trigger the schedule trigger definition
     * @param from    start time for next-fire computation
     * @return next scheduled execution time, or null if not a schedule trigger
     */
    public Instant nextFireTime(TriggerDefinition trigger, Instant from) {
        // Stub — Session 8
        return null;
    }
}
