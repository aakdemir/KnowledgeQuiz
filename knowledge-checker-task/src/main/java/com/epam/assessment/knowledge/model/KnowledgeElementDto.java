package com.epam.assessment.knowledge.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KnowledgeElementDto {
    private int id;
    private String category;
    private String question;
    private String answer;
    private LocalDateTime lastAsked;
    private List<Boolean> history;
}
