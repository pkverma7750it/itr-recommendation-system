package com.itr.model;

import java.util.List;
import java.util.Map;

public class Question {
    private String id;
    private String text;
    private String type; // TEXT, NUMBER, BOOLEAN, SELECT, MULTI_SELECT
    private List<String> options; // For SELECT type
    private Map<String, String> nextQuestionMap; // Conditional next questions
    private String nextQuestionId; // Default next question
    private String validationRegex;
    private Double minValue;
    private Double maxValue;
    private boolean required;
    
    // Constructors
    public Question() {}
    
    public Question(String id, String text, String type) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.required = true;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public List<String> getOptions() { return options; }
    public void setOptions(List<String> options) { this.options = options; }
    
    public Map<String, String> getNextQuestionMap() { return nextQuestionMap; }
    public void setNextQuestionMap(Map<String, String> nextQuestionMap) { this.nextQuestionMap = nextQuestionMap; }
    
    public String getNextQuestionId() { return nextQuestionId; }
    public void setNextQuestionId(String nextQuestionId) { this.nextQuestionId = nextQuestionId; }
    
    public String getValidationRegex() { return validationRegex; }
    public void setValidationRegex(String validationRegex) { this.validationRegex = validationRegex; }
    
    public Double getMinValue() { return minValue; }
    public void setMinValue(Double minValue) { this.minValue = minValue; }
    
    public Double getMaxValue() { return maxValue; }
    public void setMaxValue(Double maxValue) { this.maxValue = maxValue; }
    
    public boolean isRequired() { return required; }
    public void setRequired(boolean required) { this.required = required; }
}
