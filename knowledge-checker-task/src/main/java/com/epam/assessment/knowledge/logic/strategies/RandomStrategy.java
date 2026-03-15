package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.List;

public class RandomStrategy implements QuestionSelectionStrategy {
    //This strategy pattern will select indexes randomly.
    public RandomStrategy() {
    }

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if(elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Empty elements in knowledge bank");
        }

        // Between 0.0 and 1.0, also could be 0.0 but never 1.0
        int questionIndex = (int) (Math.random() * elements.size());
        // Casting to int will round down. So if it's rounded up, index will never get to 0 ,
        // Also for the size of the array, need to round down

        return elements.get(questionIndex);
    }
}
