package com.epam.assessment.knowledge.logic.strategy;

import com.epam.assessment.knowledge.logic.strategies.RandomStrategy;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RandomStrategyTest {
    private RandomStrategy strategy;
    private List<KnowledgeElement> elements;

    @BeforeEach
    public void setUp() {
        strategy = new RandomStrategy();
        elements = Arrays.asList(
            new KnowledgeElement(1, "Geography", "What is the capital of Germany?", "Berlin"),
            new KnowledgeElement(2, "History", "When did Christopher Columbus discover the Americas?", "1492"),
            new KnowledgeElement(3, "Science", "What is the chemical symbol for water?", "H2O")
        );
    }

    @Test
    public void testSelectQuestionReturnsValidElement() {
        // When
        KnowledgeElement selected = strategy.selectQuestion(elements);

        // Then
        assertNotNull(selected, "Selected question should not be null");
        assertTrue(elements.contains(selected), "Selected element should be from the provided list");
    }

    @Test
    public void testSelectQuestionWithSingleElement() {
        // Given
        List<KnowledgeElement> singleElementList = Collections.singletonList(
            new KnowledgeElement(1, "Geography", "What is the capital of Germany?", "Berlin")
        );

        // When
        KnowledgeElement selected = strategy.selectQuestion(singleElementList);

        // Then
        assertNotNull(selected, "Selected question should not be null");
        assertEquals(singleElementList.get(0), selected, "Should return the single element");
    }

    @Test
    public void testSelectQuestionWithEmptyList() {
        // Given
        List<KnowledgeElement> emptyList = Collections.emptyList();

        // When & Then
        assertThrows(IllegalArgumentException.class, () -> strategy.selectQuestion(emptyList),
            "Should throw IllegalArgumentException for empty list");
    }

    @Test
    public void testSelectQuestionWithNullList() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> strategy.selectQuestion(null),
            "Should throw IllegalArgumentException for null list");
    }
}
