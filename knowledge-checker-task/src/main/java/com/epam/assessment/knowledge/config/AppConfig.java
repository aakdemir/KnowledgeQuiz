package com.epam.assessment.knowledge.config;

import com.epam.assessment.knowledge.KnowledgeCheckerApplication;
import com.epam.assessment.knowledge.logic.strategies.AdaptiveStrategy;
import com.epam.assessment.knowledge.logic.strategies.FixedStrategy;
import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.logic.strategies.RandomStrategy;
import com.epam.assessment.knowledge.logic.strategies.SequentialStrategy;
import com.epam.assessment.knowledge.persistence.JsonPersistence;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class AppConfig {

    @Bean
    public JsonPersistence jsonPersistence(@Value("${data.file}") String filePath) {
        return new JsonPersistence(filePath);
    }

    @Bean
    public KnowledgeCheckerApplication knowledgeCheckerApplication(
            JsonPersistence jsonPersistence,
            QuestionSelectionStrategy questionSelectionStrategy) {
        return new KnowledgeCheckerApplication(jsonPersistence, questionSelectionStrategy);
    }

    @Bean
    public FixedStrategy fixedStrategy(@Value("${fixedstrategy.questionIndex}") int questionIndex) {
        return new FixedStrategy(questionIndex);
    }

    @Bean
    public SequentialStrategy sequentialStrategy() {
        return new SequentialStrategy();
    }

    @Bean
    public RandomStrategy randomStrategy() {
        return new RandomStrategy();
    }

    @Bean
    public AdaptiveStrategy adaptiveStrategy(RandomStrategy randomStrategy) {
        return new AdaptiveStrategy(randomStrategy);
    }

    @Bean
    public QuestionSelectionStrategy questionSelectionStrategy(
            @Value("${question.selection.strategy}") String strategyType,
            FixedStrategy fixedStrategy,
            SequentialStrategy sequentialStrategy,
            RandomStrategy randomStrategy,
            AdaptiveStrategy adaptiveStrategy) {

        return switch (strategyType.toUpperCase()) {
            case "FIXED" -> fixedStrategy;
            case "SEQUENTIAL" -> sequentialStrategy;
            case "RANDOM" -> randomStrategy;
            case "ADAPTIVE" -> adaptiveStrategy;
            default -> throw new IllegalArgumentException("Unknown strategy: " + strategyType);
        };
    }
}