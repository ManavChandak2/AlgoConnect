package com.algoconnect.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "algorithms")
public class AlgorithmEntity {
    @Id
    private String id;
    private String name;
    private String description;
    private String type; // e.g., "sorting", "search", "graph"
    // You can add fields: complexity, exampleInput, tags, codeSnippet, etc.

    public AlgorithmEntity() {
    }

    public AlgorithmEntity(String name, String description, String type) {
        this.name = name;
        this.description = description;
        this.type = type;
    }

    // getters & setters (generate or use Lombok)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
