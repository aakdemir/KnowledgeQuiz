package com.epam.assessment.knowledge.logic.strategy;

import com.epam.assessment.knowledge.logic.strategies.AdaptiveStrategy;
import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.logic.strategies.RandomStrategy;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdaptiveStrategyTest {

    private AdaptiveStrategy strategy;

    @BeforeEach
    public void setUp() {
        strategy = new AdaptiveStrategy(new RandomStrategy());
    }

    @Test
    public void testSelectQuestionFromEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> strategy.selectQuestion(Collections.emptyList()));
    }

    @Test
    public void testSelectQuestionWithNullList() {
        assertThrows(IllegalArgumentException.class, () -> strategy.selectQuestion(null));
    }

    @Test
    public void testSelectQuestionReturnsElement() {
        List<KnowledgeElement> elements = Arrays.asList(
            new KnowledgeElement(1, "Topic1", "Question1", "Answer1"),
            new KnowledgeElement(2, "Topic2", "Question2", "Answer2")
        );

        KnowledgeElement selected = strategy.selectQuestion(elements);

        assertNotNull(selected);
        assertTrue(elements.contains(selected));
    }

    @Test
    public void testCalculateTimeWeight() throws Exception {
        KnowledgeElement elementWithNullLastAsked = new KnowledgeElement(1, "Topic", "Question", "Answer");
        KnowledgeElement elementWithLastAsked = new KnowledgeElement(2, "Topic", "Question", "Answer", LocalDateTime.now(), null);

        Method method = AdaptiveStrategy.class.getDeclaredMethod("calculateTimeWeight", KnowledgeElement.class);
        method.setAccessible(true);

        int weightNull = (int) method.invoke(strategy, elementWithNullLastAsked);
        int weightSet = (int) method.invoke(strategy, elementWithLastAsked);

        assertEquals(1, weightNull);
        assertEquals(0, weightSet);
    }

    @Test
    public void testCalculateHistoryWeight() throws Exception {

        KnowledgeElement noHistory = new KnowledgeElement(1, "Topic", "Question", "Answer");
        KnowledgeElement correctLast = new KnowledgeElement(2, "Topic", "Question", "Answer", null, List.of(true));
        KnowledgeElement wrongLast = new KnowledgeElement(3, "Topic", "Question", "Answer", null, List.of(false));
        KnowledgeElement multipleHistoryCorrect = new KnowledgeElement(4, "Topic", "Question", "Answer", null, Arrays.asList(true, false, true));
        KnowledgeElement multipleHistoryWrong = new KnowledgeElement(5, "Topic", "Question", "Answer", null, Arrays.asList(false, true, false));
        KnowledgeElement multipleHistoryTrue = new KnowledgeElement(6, "Topic", "Question", "Answer", null, Arrays.asList(true, true));
        KnowledgeElement multipleHistoryFalse = new KnowledgeElement(7, "Topic", "Question", "Answer", null, Arrays.asList(false, false));

        Method method = AdaptiveStrategy.class.getDeclaredMethod("calculateHistoryWeight", KnowledgeElement.class);
        method.setAccessible(true);

        assertEquals(0, (int) method.invoke(strategy, noHistory));
        assertEquals(-1, (int) method.invoke(strategy, correctLast));
        assertEquals(2, (int) method.invoke(strategy, wrongLast));

        // For multiple, since it takes only the last 2
        assertEquals(1, (int) method.invoke(strategy, multipleHistoryCorrect)); // last is true
        assertEquals(1, (int) method.invoke(strategy, multipleHistoryWrong)); // last is false
        assertEquals(-2, (int) method.invoke(strategy, multipleHistoryTrue)); // last is false
        assertEquals(4, (int) method.invoke(strategy, multipleHistoryFalse)); // last is false
    }
}
