package com.itr.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class QuestionSession {
    private String sessionId;
    private List<Answer> answers;
    private Map<String, Object> profileData;
    private String currentQuestionId;
    private boolean completed;
    private String createdAt;
    private String updatedAt;
    
    public QuestionSession(String sessionId) {
        this.sessionId = sessionId;
        this.answers = new ArrayList<>();
        this.profileData = new ConcurrentHashMap<>();
        this.currentQuestionId = "Q001"; // Start with first question
        this.completed = false;
        this.createdAt = java.time.Instant.now().toString();
        this.updatedAt = this.createdAt;
    }
    
    // Getters and Setters
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    
    public List<Answer> getAnswers() { return answers; }
    public void setAnswers(List<Answer> answers) { this.answers = answers; }
    
    public Map<String, Object> getProfileData() { return profileData; }
    public void setProfileData(Map<String, Object> profileData) { this.profileData = profileData; }
    
    public String getCurrentQuestionId() { return currentQuestionId; }
    public void setCurrentQuestionId(String currentQuestionId) { this.currentQuestionId = currentQuestionId; }
    
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    
    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
    
    public void addAnswer(Answer answer) {
        this.answers.add(answer);
        this.profileData.put(answer.getQuestionId(), answer.getValue());
        this.updatedAt = java.time.Instant.now().toString();
    }
}
