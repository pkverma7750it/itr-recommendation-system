package com.itr.model;

import java.util.ArrayList;
import java.util.List;

public class Recommendation {
    private String itrType;
    private int confidenceScore;
    private String summary;
    private List<String> reasons;
    
    public Recommendation() {
        this.reasons = new ArrayList<>();
    }
    
    public String getItrType() {
        return itrType;
    }
    
    public void setItrType(String itrType) {
        this.itrType = itrType;
    }
    
    public int getConfidenceScore() {
        return confidenceScore;
    }
    
    public void setConfidenceScore(int confidenceScore) {
        this.confidenceScore = confidenceScore;
    }
    
    public String getSummary() {
        return summary;
    }
    
    public void setSummary(String summary) {
        this.summary = summary;
    }
    
    public List<String> getReasons() {
        return reasons;
    }
    
    public void setReasons(List<String> reasons) {
        this.reasons = reasons;
    }
    
    public void addReason(String reason) {
        if (this.reasons == null) {
            this.reasons = new ArrayList<>();
        }
        this.reasons.add(reason);
    }
}
