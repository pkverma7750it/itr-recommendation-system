package com.itr.model;

public class Answer {
    private String questionId;
    private Object value;
    private String timestamp;
    
    public Answer() {}
    
    public Answer(String questionId, Object value) {
        this.questionId = questionId;
        this.value = value;
        this.timestamp = java.time.Instant.now().toString();
    }
    
    public String getQuestionId() { return questionId; }
    public void setQuestionId(String questionId) { this.questionId = questionId; }
    
    public Object getValue() { return value; }
    public void setValue(Object value) { this.value = value; }
    
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
