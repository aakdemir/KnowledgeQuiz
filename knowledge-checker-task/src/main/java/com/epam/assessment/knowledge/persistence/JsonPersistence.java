package com.epam.assessment.knowledge.persistence;

import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import com.epam.assessment.knowledge.model.KnowledgeElementDto;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JsonPersistence implements KnowledgeBankPersistence {
    private String filePath;

    public JsonPersistence(String dataFilePath) {
        this.filePath = dataFilePath;
    }

    @Override
    public KnowledgeBank load() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        try {
            List<KnowledgeElementDto> elements = mapper.readValue(
                    new File(filePath),
                    new TypeReference<>() {
                    }
            );

            return new KnowledgeBank(convertElements(elements));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private List<KnowledgeElement> convertElements(List<KnowledgeElementDto> knowledgeElements) {
        List<KnowledgeElement> knowledgeElementList = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.typeMap(KnowledgeElementDto.class, KnowledgeElement.class)
                .addMapping(KnowledgeElementDto::getCategory, KnowledgeElement::setTopic);
        for(KnowledgeElementDto knowledgeElement:knowledgeElements) {
            knowledgeElementList.add(modelMapper.map(knowledgeElement, KnowledgeElement.class));
        }
        return knowledgeElementList;
    }

    @Override
    public void save(KnowledgeBank knowledgeBank) {
        File file = new File(filePath);
        file.getParentFile().mkdirs();

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        try {
            List<KnowledgeElementDto> dtos = knowledgeBank.getElements()
                    .stream()
                    .map(element -> new KnowledgeElementDto(
                            element.getId(),
                            element.getTopic(),     // category
                            element.getQuestion(),
                            element.getAnswer(),
                            element.getLastAsked(),
                            element.getHistory()
                    ))
                    .toList();

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, dtos);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
