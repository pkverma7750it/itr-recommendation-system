package com.itr.controller;

import com.itr.model.TaxPayerProfile;
import com.itr.model.Recommendation;
import com.itr.service.DroolsRuleEngineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/itr")
@CrossOrigin(origins = "*")
public class ITRController {
    
    @Autowired
    private DroolsRuleEngineService ruleEngineService;
    
    @PostMapping("/recommend")
    public Map<String, Object> recommend(@RequestBody TaxPayerProfile profile) {
        List<Recommendation> recommendations = ruleEngineService.evaluate(profile);
        
        Map<String, Object> response = new HashMap<>();
        response.put("recommendations", recommendations);
        response.put("totalRulesFired", recommendations.size());
        
        if (!recommendations.isEmpty()) {
            response.put("bestMatch", recommendations.get(0));
        } else {
            response.put("message", "No matching ITR form found. Please consult a tax professional.");
        }
        
        return response;
    }
    
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "UP");
        status.put("service", "ITR Recommendation Engine with Drools");
        return status;
    }
}
