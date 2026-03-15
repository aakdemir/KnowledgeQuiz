package com.epam.assessment.knowledge;


import com.epam.assessment.knowledge.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class KnowledgeChecker {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        KnowledgeCheckerApplication app = context.getBean(KnowledgeCheckerApplication.class);
        app.run();
    }
}
