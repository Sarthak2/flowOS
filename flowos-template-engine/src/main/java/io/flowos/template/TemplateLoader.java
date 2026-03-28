package io.flowos.template;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.flowos.shared.workflow.WorkflowTemplateDefinition;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.Arrays;

/**
 * Loads workflow template JSON files from the classpath (templates/ directory).
 * Templates follow the WorkflowTemplateDefinition schema.
 */
@Component
@RequiredArgsConstructor
public class TemplateLoader {

    private static final String TEMPLATES_PATTERN = "classpath:templates/**/*.json";

    private final ObjectMapper objectMapper;

    /**
     * Load all templates from the classpath templates directory.
     */
    public Flux<WorkflowTemplateDefinition> loadAll() {
        // Stub — Session 6: use PathMatchingResourcePatternResolver, deserialise each JSON file
        return Flux.empty();
    }

    /**
     * Load a single template by its slug (e.g. "hair_salon_appointment_reminder").
     */
    public Mono<WorkflowTemplateDefinition> loadBySlug(String slug) {
        // Stub — Session 6: scan templates, filter by definition.slug
        return Mono.empty();
    }

    /**
     * Load templates for a specific business type (e.g. "hair_salon").
     */
    public Flux<WorkflowTemplateDefinition> loadByBusinessType(String businessType) {
        // Stub — Session 6
        return Flux.empty();
    }
}
