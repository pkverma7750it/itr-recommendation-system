package com.itr.controller;

import com.itr.model.Question;
import com.itr.model.Answer;
import com.itr.model.QuestionSession;
import com.itr.model.TaxPayerProfile;
import com.itr.model.Recommendation;
import com.itr.service.QuestionnaireService;
import com.itr.service.DroolsRuleEngineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/questionnaire")
@CrossOrigin(origins = "*")
public class QuestionController {
    
    @Autowired
    private QuestionnaireService questionnaireService;
    
    @Autowired
    private DroolsRuleEngineService ruleEngineService;
    
    @PostMapping("/start")
    public Map<String, Object> startSession(@RequestBody(required = false) Map<String, String> request) {
        String sessionId = request != null && request.containsKey("sessionId") 
            ? request.get("sessionId") 
            : UUID.randomUUID().toString();
        
        QuestionSession session = questionnaireService.getOrCreateSession(sessionId);
        Question firstQuestion = questionnaireService.getFirstQuestion();
        
        Map<String, Object> response = new HashMap<>();
        response.put("sessionId", sessionId);
        response.put("question", firstQuestion);
        response.put("progress", getProgress(session));
        response.put("isComplete", false);
        
        return response;
    }
    
    @PostMapping("/answer")
    public Map<String, Object> submitAnswer(@RequestBody Map<String, Object> request) {
        String sessionId = (String) request.get("sessionId");
        String questionId = (String) request.get("questionId");
        Object value = request.get("value");
        
        QuestionSession session = questionnaireService.getOrCreateSession(sessionId);
        Answer answer = new Answer(questionId, value);
        
        Question nextQuestion = questionnaireService.getNextQuestion(session, answer);
        
        Map<String, Object> response = new HashMap<>();
        response.put("sessionId", sessionId);
        response.put("isComplete", session.isCompleted());
        response.put("progress", getProgress(session));
        
        if (session.isCompleted()) {
            // Build profile and get recommendations
            Map<String, Object> profileData = questionnaireService.buildTaxProfile(session);
            TaxPayerProfile profile = mapToTaxPayerProfile(profileData);
            List<Recommendation> recommendations = ruleEngineService.evaluate(profile);
            
            response.put("recommendations", recommendations);
            if (!recommendations.isEmpty()) {
                response.put("bestMatch", recommendations.get(0));
            }
            response.put("profile", profileData);
        } else {
            response.put("question", nextQuestion);
        }
        
        return response;
    }
    
    @GetMapping("/session/{sessionId}")
    public Map<String, Object> getSession(@PathVariable String sessionId) {
        QuestionSession session = questionnaireService.getOrCreateSession(sessionId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("sessionId", sessionId);
        response.put("answers", session.getAnswers());
        response.put("progress", getProgress(session));
        response.put("isComplete", session.isCompleted());
        
        return response;
    }
    
    private Map<String, Object> getProgress(QuestionSession session) {
        Map<String, Object> progress = new HashMap<>();
        progress.put("totalQuestions", 16);
        progress.put("answeredQuestions", session.getAnswers().size());
        progress.put("percentage", (session.getAnswers().size() * 100) / 16);
        return progress;
    }
    
    private TaxPayerProfile mapToTaxPayerProfile(Map<String, Object> data) {
        TaxPayerProfile profile = new TaxPayerProfile();
        
        profile.setIndividual(getBoolean(data, "individual"));
        profile.setHUF(getBoolean(data, "HUF"));
        profile.setCompany(getBoolean(data, "company"));
        profile.setFirm(getBoolean(data, "firm"));
        profile.setLLP(getBoolean(data, "LLP"));
        profile.setAOP(getBoolean(data, "AOP"));
        profile.setTrust(getBoolean(data, "trust"));
        profile.setPoliticalParty(getBoolean(data, "politicalParty"));
        
        profile.setResidentialStatus(getString(data, "residentialStatus"));
        profile.setTotalIncome(getDouble(data, "totalIncome"));
        profile.setHasBusinessIncome(getBoolean(data, "hasBusinessIncome"));
        profile.setHasProfessionalIncome(getBoolean(data, "hasProfessionalIncome"));
        profile.setHasCapitalGains(getBoolean(data, "hasCapitalGains"));
        profile.setHasForeignIncome(getBoolean(data, "hasForeignIncome"));
        profile.setHasForeignAssets(getBoolean(data, "hasForeignAssets"));
        profile.setHousePropertyCount(getInt(data, "housePropertyCount"));
        profile.setAgriculturalIncome(getDouble(data, "agriculturalIncome"));
        profile.setDirector(getBoolean(data, "director"));
        profile.setHasUnlistedShares(getBoolean(data, "hasUnlistedShares"));
        profile.setClaimsSection11(getBoolean(data, "claimsSection11"));
        
        return profile;
    }
    
    private boolean getBoolean(Map<String, Object> data, String key) {
        Object value = data.get(key);
        return value instanceof Boolean ? (Boolean) value : false;
    }
    
    private String getString(Map<String, Object> data, String key) {
        Object value = data.get(key);
        return value != null ? value.toString() : null;
    }
    
    private double getDouble(Map<String, Object> data, String key) {
        Object value = data.get(key);
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        return 0.0;
    }
    
    private int getInt(Map<String, Object> data, String key) {
        Object value = data.get(key);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return 0;
    }
}
