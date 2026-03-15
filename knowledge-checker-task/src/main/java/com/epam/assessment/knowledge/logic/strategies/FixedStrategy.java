package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.List;

public class FixedStrategy implements QuestionSelectionStrategy {
    //This strategy pattern will always use same question index.
    private int questionIndex;

    public FixedStrategy(int questionIndex) {
        this.questionIndex = questionIndex;
    }

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if(elements == null || elements.isEmpty() || questionIndex < 0 || questionIndex >= elements.size()) {
            throw new IllegalArgumentException("Invalid question index or empty elements in knowledge bank");
        }

        return elements.get(questionIndex);
    }
}
