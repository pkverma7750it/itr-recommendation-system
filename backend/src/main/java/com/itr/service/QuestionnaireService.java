package com.itr.service;

import com.itr.model.Question;
import com.itr.model.Answer;
import com.itr.model.QuestionSession;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class QuestionnaireService {
    
    private final Map<String, Question> questionMap = new ConcurrentHashMap<>();
    private final Map<String, QuestionSession> sessions = new ConcurrentHashMap<>();
    
    public QuestionnaireService() {
        buildQuestionnaire();
    }
    
    private void buildQuestionnaire() {
        // Q001: Entity Type
        Question q1 = new Question("Q001", "What is your entity type?", "SELECT");
        q1.setOptions(Arrays.asList("Individual", "HUF (Hindu Undivided Family)", "Company", "Firm", "LLP", "AOP/BOI", "Trust/Charitable Institution", "Political Party"));
        q1.setNextQuestionMap(Map.of(
            "Individual", "Q002",
            "HUF (Hindu Undivided Family)", "Q003",
            "Company", "Q020",
            "Firm", "Q021",
            "LLP", "Q021",
            "AOP/BOI", "Q021",
            "Trust/Charitable Institution", "Q022",
            "Political Party", "Q022"
        ));
        questionMap.put("Q001", q1);
        
        // Q002: Residential Status (for Individuals)
        Question q2 = new Question("Q002", "What is your residential status?", "SELECT");
        q2.setOptions(Arrays.asList("Resident", "Non-Resident (NRI)", "Resident but Not Ordinarily Resident (RNOR)"));
        q2.setNextQuestionId("Q003");
        questionMap.put("Q002", q2);
        
        // Q003: Total Income
        Question q3 = new Question("Q003", "What is your total annual income (in ₹)?", "NUMBER");
        q3.setMinValue(0.0);
        q3.setMaxValue(1000000000.0);
        q3.setNextQuestionId("Q004");
        questionMap.put("Q003", q3);
        
        // Q004: Salary/Pension Income
        Question q4 = new Question("Q004", "Do you have income from salary or pension?", "BOOLEAN");
        q4.setNextQuestionId("Q005");
        questionMap.put("Q004", q4);
        
        // Q005: Business/Professional Income
        Question q5 = new Question("Q005", "Do you have income from business or profession?", "BOOLEAN");
        q5.setNextQuestionId("Q006");
        questionMap.put("Q005", q5);
        
        // Q006: Capital Gains
        Question q6 = new Question("Q006", "Do you have any capital gains (from shares, mutual funds, property sale)?", "BOOLEAN");
        q6.setNextQuestionId("Q007");
        questionMap.put("Q006", q6);
        
        // Q007: House Properties
        Question q7 = new Question("Q007", "How many house properties do you own?", "NUMBER");
        q7.setMinValue(0.0);
        q7.setMaxValue(100.0);
        q7.setNextQuestionId("Q008");
        questionMap.put("Q007", q7);
        
        // Q008: Agricultural Income
        Question q8 = new Question("Q008", "What is your agricultural income (in ₹)?", "NUMBER");
        q8.setMinValue(0.0);
        q8.setMaxValue(10000000.0);
        q8.setNextQuestionId("Q009");
        questionMap.put("Q008", q8);
        
        // Q009: Director in Company
        Question q9 = new Question("Q009", "Are you a director in a company?", "BOOLEAN");
        q9.setNextQuestionId("Q010");
        questionMap.put("Q009", q9);
        
        // Q010: Unlisted Equity Shares
        Question q10 = new Question("Q010", "Do you have investments in unlisted equity shares?", "BOOLEAN");
        q10.setNextQuestionId("Q011");
        questionMap.put("Q010", q10);
        
        // Q011: Foreign Income/Assets
        Question q11 = new Question("Q011", "Do you have any foreign income or foreign assets?", "BOOLEAN");
        q11.setNextQuestionId("Q012");
        questionMap.put("Q011", q11);
        
        // Q012: Presumptive Taxation
        Question q12 = new Question("Q012", "Do you opt for presumptive taxation scheme (44AD/44ADA/44AE)?", "BOOLEAN");
        q12.setNextQuestionId("Q013");
        questionMap.put("Q012", q12);
        
        // Q013: TDS Deducted
        Question q13 = new Question("Q013", "Has TDS been deducted from any of your income?", "BOOLEAN");
        q13.setNextQuestionId("Q014");
        questionMap.put("Q013", q13);
        
        // Q014: High Value Transactions
        Question q14 = new Question("Q014", "Have you made any high-value transactions (₹1Cr+ in bank, ₹2L+ foreign travel, ₹1L+ electricity)?", "BOOLEAN");
        q14.setNextQuestionId("Q015");
        questionMap.put("Q014", q14);
        
        // Q015: Losses to Carry Forward
        Question q15 = new Question("Q015", "Do you have any losses that you want to carry forward?", "BOOLEAN");
        q15.setNextQuestionId("Q016");
        questionMap.put("Q015", q15);
        
        // Q016: Section 11 Exemption (for Trusts)
        Question q16 = new Question("Q016", "Are you claiming exemption under Section 11 (for charitable/religious purposes)?", "BOOLEAN");
        q16.setNextQuestionId("COMPLETE");
        questionMap.put("Q016", q16);
        
        // Q020: Company specific - Section 11
        Question q20 = new Question("Q020", "Are you claiming exemption under Section 11?", "BOOLEAN");
        q20.setNextQuestionId("COMPLETE");
        questionMap.put("Q020", q20);
        
        // Q021: Firm/LLP/AOP specific - Business Income
        Question q21 = new Question("Q021", "What is your total income (in ₹)?", "NUMBER");
        q21.setMinValue(0.0);
        q21.setNextQuestionId("COMPLETE");
        questionMap.put("Q021", q21);
        
        // Q022: Trust/Political Party specific - Section 11
        Question q22 = new Question("Q022", "Are you claiming exemption under Section 11?", "BOOLEAN");
        q22.setNextQuestionId("COMPLETE");
        questionMap.put("Q022", q22);
    }
    
    public Question getFirstQuestion() {
        return questionMap.get("Q001");
    }
    
    public Question getQuestion(String questionId) {
        return questionMap.get(questionId);
    }
    
    public QuestionSession getOrCreateSession(String sessionId) {
        return sessions.computeIfAbsent(sessionId, QuestionSession::new);
    }
    
    public Question getNextQuestion(QuestionSession session, Answer answer) {
        session.addAnswer(answer);
        
        Question currentQuestion = questionMap.get(answer.getQuestionId());
        if (currentQuestion == null) {
            session.setCompleted(true);
            return null;
        }
        
        String nextId = currentQuestion.getNextQuestionId();
        
        // Check conditional navigation
        if (currentQuestion.getNextQuestionMap() != null) {
            String answerKey = answer.getValue().toString();
            if (currentQuestion.getNextQuestionMap().containsKey(answerKey)) {
                nextId = currentQuestion.getNextQuestionMap().get(answerKey);
            }
        }
        
        if ("COMPLETE".equals(nextId)) {
            session.setCompleted(true);
            return null;
        }
        
        session.setCurrentQuestionId(nextId);
        return questionMap.get(nextId);
    }
    
    public Map<String, Object> buildTaxProfile(QuestionSession session) {
        Map<String, Object> profile = new HashMap<>();
        
        // Map answers to TaxPayerProfile fields
        for (Answer answer : session.getAnswers()) {
            switch (answer.getQuestionId()) {
                case "Q001":
                    String entityType = answer.getValue().toString();
                    profile.put("individual", "Individual".equals(entityType));
                    profile.put("HUF", "HUF".equals(entityType));
                    profile.put("company", "Company".equals(entityType));
                    profile.put("firm", "Firm".equals(entityType));
                    profile.put("LLP", "LLP".equals(entityType));
                    profile.put("AOP", "AOP/BOI".equals(entityType));
                    profile.put("trust", "Trust/Charitable Institution".equals(entityType));
                    profile.put("politicalParty", "Political Party".equals(entityType));
                    break;
                case "Q002":
                    profile.put("residentialStatus", answer.getValue().toString());
                    break;
                case "Q003":
                case "Q021":
                    profile.put("totalIncome", answer.getValue());
                    break;
                case "Q004":
                    // Salary income - used for ITR-1 eligibility
                    break;
                case "Q005":
                    profile.put("hasBusinessIncome", answer.getValue());
                    profile.put("hasProfessionalIncome", answer.getValue());
                    break;
                case "Q006":
                    profile.put("hasCapitalGains", answer.getValue());
                    break;
                case "Q007":
                    profile.put("housePropertyCount", answer.getValue());
                    break;
                case "Q008":
                    profile.put("agriculturalIncome", answer.getValue());
                    break;
                case "Q009":
                    profile.put("director", answer.getValue());
                    break;
                case "Q010":
                    profile.put("hasUnlistedShares", answer.getValue());
                    break;
                case "Q011":
                    profile.put("hasForeignIncome", answer.getValue());
                    profile.put("hasForeignAssets", answer.getValue());
                    break;
                case "Q012":
                    profile.put("presumptiveIncome", answer.getValue());
                    break;
                case "Q016":
                case "Q020":
                case "Q022":
                    profile.put("claimsSection11", answer.getValue());
                    break;
            }
        }
        
        return profile;
    }
}
