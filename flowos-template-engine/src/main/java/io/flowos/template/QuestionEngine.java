package io.flowos.template;

import io.flowos.shared.workflow.QuestionDefinition;
import io.flowos.shared.workflow.WorkflowTemplateDefinition;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * Drives the onboarding question flow for workflow setup.
 * Determines which questions to show based on previous answers (branching logic).
 */
@Component
@RequiredArgsConstructor
public class QuestionEngine {

    /**
     * Get the ordered list of questions for a template's setup flow.
     */
    public List<QuestionDefinition> getQuestions(WorkflowTemplateDefinition template) {
        // Stub — Session 5: return template.questions() sorted by order
        return template.questions() != null ? template.questions() : List.of();
    }

    /**
     * Evaluate branching logic to determine next question after an answer is given.
     *
     * @param currentQuestionKey key of the just-answered question
     * @param answer             the user's answer
     * @param allQuestions       full question list from the template
     * @return next question key, or null if no more questions
     */
    public String nextQuestion(String currentQuestionKey, Object answer, List<QuestionDefinition> allQuestions) {
        // Stub — Session 5: evaluate conditionals in question.showIf
        return null;
    }

    /**
     * Validate that all required answers are present before workflow activation.
     */
    public List<String> validateAnswers(WorkflowTemplateDefinition template, Map<String, Object> answers) {
        // Stub — Session 5: check required questions have non-empty answers
        return List.of();
    }
}
