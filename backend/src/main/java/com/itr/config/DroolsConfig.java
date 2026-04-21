package com.itr.config;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.Message;
import org.kie.api.builder.ReleaseId;
import org.kie.api.runtime.KieContainer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import java.io.IOException;
import java.io.InputStream;

@Configuration
public class DroolsConfig {
    
    private static final String RULES_PATH = "rules/";
    
    @Bean
    public KieContainer kieContainer() throws IOException {
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
        
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("classpath*:" + RULES_PATH + "**/*.drl");
        
        System.out.println("Found " + resources.length + " DRL files");
        
        for (Resource resource : resources) {
            String filename = resource.getFilename();
            System.out.println("Processing DRL file: " + filename);
            
            // Read the content to verify
            try (InputStream is = resource.getInputStream()) {
                byte[] content = is.readAllBytes();
                String drlContent = new String(content);
                System.out.println("DRL content length: " + drlContent.length() + " bytes");
                System.out.println("First 200 chars: " + drlContent.substring(0, Math.min(200, drlContent.length())));
            }
            
            String path = "src/main/resources/" + RULES_PATH + filename;
            kieFileSystem.write(path, kieServices.getResources().newInputStreamResource(resource.getInputStream()));
        }
        
        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();
        
        if (kieBuilder.getResults().hasMessages(Message.Level.ERROR)) {
            System.out.println("Drools compilation errors:");
            for (Message msg : kieBuilder.getResults().getMessages()) {
                System.out.println("  " + msg.getText());
            }
            throw new RuntimeException("Drools compilation errors");
        } else {
            System.out.println("Drools compilation successful!");
            for (Message msg : kieBuilder.getResults().getMessages()) {
                System.out.println("Info: " + msg.getText());
            }
        }
        
        ReleaseId releaseId = kieServices.getRepository().getDefaultReleaseId();
        KieContainer kieContainer = kieServices.newKieContainer(releaseId);
        
        // Verify rules are loaded
        int ruleCount = kieContainer.getKieBase().getKiePackages().stream()
            .flatMap(pkg -> pkg.getRules().stream())
            .mapToInt(r -> 1)
            .sum();
        System.out.println("Total rules loaded: " + ruleCount);
        
        return kieContainer;
    }
}
