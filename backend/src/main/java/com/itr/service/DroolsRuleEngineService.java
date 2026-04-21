package com.itr.service;

import com.itr.model.TaxPayerProfile;
import com.itr.model.Recommendation;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class DroolsRuleEngineService {
    
    private static final Logger log = LoggerFactory.getLogger(DroolsRuleEngineService.class);
    
    @Autowired
    private KieContainer kieContainer;
    
    @PostConstruct
    public void init() {
        log.info("Drools Rule Engine Service initialized");
        // Print available rules
        int ruleCount = kieContainer.getKieBase().getKiePackages().stream()
            .flatMap(pkg -> pkg.getRules().stream())
            .mapToInt(r -> 1)
            .sum();
        log.info("Available rules in KieBase: {}", ruleCount);
        kieContainer.getKieBase().getKiePackages().forEach(pkg -> {
            pkg.getRules().forEach(rule -> {
                log.info("  Rule: {}", rule.getName());
            });
        });
    }
    
    public List<Recommendation> evaluate(TaxPayerProfile profile) {
        log.info("=== Evaluating profile with Drools ===");
        log.info("Profile: isIndividual={}, residentialStatus={}, totalIncome={}", 
                 profile.isIndividual(), profile.getResidentialStatus(), profile.getTotalIncome());
        log.info("Business={}, CapitalGains={}, HouseCount={}", 
                 profile.hasBusinessIncome(), profile.hasCapitalGains(), profile.getHousePropertyCount());
        
        KieSession kieSession = kieContainer.newKieSession();
        List<Recommendation> recommendations = new ArrayList<>();
        
        try {
            // Insert the profile
            kieSession.insert(profile);
            log.info("Inserted profile into session");
            
            // Fire all rules
            int rulesFired = kieSession.fireAllRules();
            log.info("Total rules fired: {}", rulesFired);
            
            // Collect recommendations
            for (Object obj : kieSession.getObjects()) {
                log.info("Object in session: {}", obj.getClass().getSimpleName());
                if (obj instanceof Recommendation) {
                    Recommendation rec = (Recommendation) obj;
                    recommendations.add(rec);
                    log.info("Found recommendation: {} with score {}", rec.getItrType(), rec.getConfidenceScore());
                }
            }
            
        } catch (Exception e) {
            log.error("Error during rule evaluation", e);
        } finally {
            kieSession.dispose();
        }
        
        return recommendations;
    }
}
