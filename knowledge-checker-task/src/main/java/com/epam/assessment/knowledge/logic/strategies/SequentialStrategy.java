package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.List;

public class SequentialStrategy implements QuestionSelectionStrategy {
    //This Pattern strategy will use questions in sequential order.
    private int questionIndex=0;

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if(elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Elements in knowledge bank cannot be null or empty");
        }

        //When the size of the elements is equal to the question index, it will reset and begin from 0.
        if(questionIndex >= elements.size()) {
            questionIndex%=elements.size();
        }

        KnowledgeElement knowledgeElement = elements.get(questionIndex);
        questionIndex++;

        return knowledgeElement;
    }
}
