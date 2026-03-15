package com.epam.assessment.knowledge;

import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import com.epam.assessment.knowledge.persistence.JsonPersistence;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;


public class KnowledgeCheckerApplication {

    private final JsonPersistence jsonPersistence;
    private final QuestionSelectionStrategy strategy;

    public KnowledgeCheckerApplication(JsonPersistence jsonPersistence,
                                       QuestionSelectionStrategy strategy) {
        this.jsonPersistence = jsonPersistence;
        this.strategy = strategy;
    }

    //Method is too long will be parced to functions
    public void run() {
        int geoSuccessfulAnswers = 0;
        int historySuccessfulAnswers = 0;
        int cultureSuccessfulAnswers = 0;
        int scienceSuccessfulAnswers = 0;
        int foodSuccessfulAnswers = 0;
        int artSuccessfulAnswers = 0;
        int natureSuccessfulAnswers = 0;

        int geoAskedQuestions = 0;
        int historyAskedQuestions = 0;
        int cultureAskedQuestions = 0;
        int scienceAskedQuestions = 0;
        int foodAskedQuestions = 0;
        int artAskedQuestions = 0;
        int natureAskedQuestions = 0;

        System.out.println("Welcome to the Knowledge Bank Application!\n" +
                "This application will test your knowledge on the following topics: Geography, History, Culture, Science, Food & Cooking, Art, Nature\n" +
                "Total questions in the knowledge bank: 25\n" +
                "You will be asked questions from various categories.\n" +
                "If you want to exit, type '/exit' as your answer.");

        KnowledgeBank knowledgeBank = jsonPersistence.load();
        Scanner scanner = new Scanner(System.in);

        while(true){
            KnowledgeElement element = strategy.selectQuestion(knowledgeBank.getElements());

            System.out.println("Question: " + element.getQuestion());
            System.out.print("Your answer: ");

            String answer = scanner.nextLine();

            if (answer.equals("/exit")) {
                System.out.println("Your performance: \n");
                if(geoAskedQuestions > 0) {
                    System.out.println("Geography - Asked: " + geoAskedQuestions + ", Correct: " + geoSuccessfulAnswers + ",Percentage: " + Math.round(geoSuccessfulAnswers * 100.0 / geoAskedQuestions) + "%");
                }
                if(historyAskedQuestions > 0) {
                    System.out.println("History - Asked: " + historyAskedQuestions + ", Correct: " + historySuccessfulAnswers + ",Percentage: " + Math.round(historySuccessfulAnswers * 100.0 / historyAskedQuestions) + "%");
                }
                if(cultureAskedQuestions > 0) {
                    System.out.println("Culture - Asked: " + cultureAskedQuestions + ", Correct: " + cultureSuccessfulAnswers + ",Percentage: " + Math.round(cultureSuccessfulAnswers * 100.0 / cultureAskedQuestions) + "%");
                }
                if(scienceAskedQuestions > 0) {
                    System.out.println("Science - Asked: " + scienceAskedQuestions + ", Correct: " + scienceSuccessfulAnswers + ",Percentage: " + Math.round(scienceSuccessfulAnswers * 100.0 / scienceAskedQuestions) + "%");
                }
                if(foodAskedQuestions > 0) {
                    System.out.println("Food & Cooking - Asked: " + foodAskedQuestions + ", Correct: " + foodSuccessfulAnswers + ",Percentage: " + Math.round(foodSuccessfulAnswers * 100.0 / foodAskedQuestions) + "%");
                }
                if(artAskedQuestions > 0) {
                    System.out.println("Art - Asked: " + artAskedQuestions + ", Correct: " + artSuccessfulAnswers + ",Percentage: " + Math.round(artSuccessfulAnswers * 100.0 / artAskedQuestions) + "%");
                }
                if(natureAskedQuestions > 0) {
                    System.out.println("Nature - Asked: " + natureAskedQuestions + ", Correct: " + natureSuccessfulAnswers + ",Percentage: " + Math.round(natureSuccessfulAnswers * 100.0 / natureAskedQuestions) + "%");
                }
                return;
            }

            element.setLastAsked(LocalDateTime.now());

            if(element.getTopic().equalsIgnoreCase("Geography")) {
                geoAskedQuestions++;
            } else if(element.getTopic().equalsIgnoreCase("History")) {
                historyAskedQuestions++;
            } else if(element.getTopic().equalsIgnoreCase("Culture")) {
                cultureAskedQuestions++;
            } else if(element.getTopic().equalsIgnoreCase("Science")) {
                scienceAskedQuestions++;
            } else if(element.getTopic().equalsIgnoreCase("Food & Cooking")) {
                foodAskedQuestions++;
            } else if(element.getTopic().equalsIgnoreCase("Art")) {
                artAskedQuestions++;
            } else if(element.getTopic().equalsIgnoreCase("Nature")) {
                natureAskedQuestions++;
            }

            if(element.getHistory() == null)
                element.setHistory(new ArrayList<>());

            if (answer.equalsIgnoreCase(element.getAnswer())) {
                element.getHistory().add(Boolean.TRUE);
                if(element.getTopic().equalsIgnoreCase("Geography")) {
                    geoSuccessfulAnswers++;
                } else if(element.getTopic().equalsIgnoreCase("History")) {
                    historySuccessfulAnswers++;
                } else if(element.getTopic().equalsIgnoreCase("Culture")) {
                    cultureSuccessfulAnswers++;
                } else if(element.getTopic().equalsIgnoreCase("Science")) {
                    scienceSuccessfulAnswers++;
                } else if(element.getTopic().equalsIgnoreCase("Food & Cooking")) {
                    foodSuccessfulAnswers++;
                } else if(element.getTopic().equalsIgnoreCase("Art")) {
                    artSuccessfulAnswers++;
                } else if(element.getTopic().equalsIgnoreCase("Nature")) {
                    natureSuccessfulAnswers++;
                }
                System.out.println("Correct! Well done.");
            } else {
                element.getHistory().add(Boolean.FALSE);
                System.out.println("Incorrect. The correct answer is: " + element.getAnswer());
            }

            jsonPersistence.save(knowledgeBank);
        }
    }
}