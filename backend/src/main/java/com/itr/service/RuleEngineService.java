package com.itr.service;

import com.itr.model.TaxPayerProfile;
import com.itr.model.Recommendation;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class RuleEngineService {
    
    private static final Logger log = LoggerFactory.getLogger(RuleEngineService.class);
    
    @Autowired
    private KieContainer kieContainer;
    
    public List<Recommendation> evaluate(TaxPayerProfile profile) {
        log.info("Evaluating profile: Individual={}, Income={}, Business={}", 
                 profile.isIndividual(), profile.getTotalIncome(), profile.hasBusinessIncome());
        
        KieSession kieSession = kieContainer.newKieSession();
        List<Recommendation> recommendations = new ArrayList<>();
        
        try {
            kieSession.insert(profile);
            int rulesFired = kieSession.fireAllRules();
            log.info("Rules fired: {}", rulesFired);
            
            for (Object obj : kieSession.getObjects()) {
                log.debug("Object in session: {}", obj.getClass().getSimpleName());
                if (obj instanceof Recommendation) {
                    recommendations.add((Recommendation) obj);
                }
            }
        } catch (Exception e) {
            log.error("Error evaluating rules", e);
        } finally {
            kieSession.dispose();
        }
        
        log.info("Found {} recommendations", recommendations.size());
        return recommendations;
    }
}
