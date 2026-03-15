package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class AdaptiveStrategy implements QuestionSelectionStrategy {
    //This pattern will select question based on the weight which is calculated by history and time
    private Map<KnowledgeElement,Integer> questionMap = new HashMap<>();
    private RandomStrategy randomStrategy;

    public AdaptiveStrategy(RandomStrategy randomStrategy) {
        this.randomStrategy = randomStrategy;
    }

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if(elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Invalid question index or empty elements in knowledge bank");
        }

        elements.forEach(element -> {
            if(!questionMap.containsKey(element)) {
                int totalWeight = calculateTimeWeight(element) + calculateHistoryWeight(element);
                questionMap.put(element, totalWeight);
            }
        });

        // Filter top 5 questions based on the weight
        List<KnowledgeElement> topElements = questionMap.entrySet().stream()
                .sorted(Map.Entry.<KnowledgeElement, Integer> comparingByValue().reversed())
                        .limit(5).map(Map.Entry::getKey).toList();

        // Select the random question from top 5
        return randomStrategy.selectQuestion(topElements);
    }

    private int calculateTimeWeight(KnowledgeElement element) {
        if(element.getLastAsked() == null) {
            return 1;
        }

        return 0;
    }

    private int calculateHistoryWeight(KnowledgeElement element) {
        int score = 0;
        List<Boolean> histList = element.getHistory();

        if(histList == null || histList.isEmpty()) {
            return 0;
        }
        List<Boolean> recents;
        if(histList.size() >= 2) {
            recents = histList.subList(histList.size()-2,histList.size());
        } else {
            recents = histList;
        }


        for(Boolean recent : recents) {
            if(recent) {
                score--;
            } else {
                score=score+2;
            }
        }

        return score;
    }
}
