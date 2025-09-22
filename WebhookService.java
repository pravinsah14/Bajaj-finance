package com.bajajfinserv.webhookchallenge.service;

import com.bajajfinserv.webhookchallenge.model.SubmissionRequest;
import com.bajajfinserv.webhookchallenge.model.WebhookRequest;
import com.bajajfinserv.webhookchallenge.model.WebhookResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(WebhookService.class);
    
    private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String SUBMIT_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
    
    private final RestTemplate restTemplate;
    
    public WebhookService() {
        this.restTemplate = new RestTemplate();
    }

    @Override
    public void run(String... args) throws Exception {
        logger.info("Starting webhook challenge application...");
        
        try {
            // Step 1: Generate webhook
            WebhookResponse webhookResponse = generateWebhook();
            
            if (webhookResponse != null && webhookResponse.getWebhook() != null && webhookResponse.getAccessToken() != null) {
                logger.info("Webhook generated successfully");
                
                // Step 2: Determine question based on registration number
                String regNo = "REG12347"; // Using the example from PDF
                String sqlQuery = getSqlQueryBasedOnRegNo(regNo);
                
                // Step 3: Submit the solution
                submitSolution(webhookResponse.getAccessToken(), sqlQuery);
                
                logger.info("Challenge completed successfully!");
            } else {
                logger.error("Failed to generate webhook or receive proper response");
            }
        } catch (Exception e) {
            logger.error("Error during webhook challenge execution: ", e);
        }
    }
    
    private WebhookResponse generateWebhook() {
        try {
            WebhookRequest request = new WebhookRequest("John Doe", "REG12347", "john@example.com");
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);
            
            logger.info("Sending POST request to generate webhook...");
            ResponseEntity<WebhookResponse> response = restTemplate.exchange(
                GENERATE_WEBHOOK_URL, 
                HttpMethod.POST, 
                entity, 
                WebhookResponse.class
            );
            
            if (response.getStatusCode().is2xxSuccessful()) {
                logger.info("Webhook generation successful");
                return response.getBody();
            } else {
                logger.error("Webhook generation failed with status: {}", response.getStatusCode());
                return null;
            }
        } catch (Exception e) {
            logger.error("Error generating webhook: ", e);
            return null;
        }
    }
    
    private String getSqlQueryBasedOnRegNo(String regNo) {
        // Extract last two digits from registration number
        String lastTwoDigits = regNo.substring(regNo.length() - 2);
        int lastTwoDigitsInt = Integer.parseInt(lastTwoDigits);
        
        logger.info("Registration number: {}, Last two digits: {}", regNo, lastTwoDigits);
        
        if (lastTwoDigitsInt % 2 == 1) {
            // Odd - Question 1
            logger.info("Registration number is odd, using Question 1");
            return getQuestion1SqlQuery();
        } else {
            // Even - Question 2
            logger.info("Registration number is even, using Question 2");
            return getQuestion2SqlQuery();
        }
    }
    
    private String getQuestion1SqlQuery() {
        // Question 1 SQL solution - This is a placeholder
        // In a real scenario, you would implement the actual SQL based on the Google Drive link
        return "SELECT * FROM employees WHERE department = 'IT' ORDER BY salary DESC LIMIT 10";
    }
    
    private String getQuestion2SqlQuery() {
        // Question 2 SQL solution - This is a placeholder
        // In a real scenario, you would implement the actual SQL based on the Google Drive link
        return "SELECT customer_id, COUNT(*) as order_count FROM orders GROUP BY customer_id HAVING COUNT(*) > 5";
    }
    
    private void submitSolution(String accessToken, String sqlQuery) {
        try {
            SubmissionRequest request = new SubmissionRequest(sqlQuery);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);
            
            HttpEntity<SubmissionRequest> entity = new HttpEntity<>(request, headers);
            
            logger.info("Submitting solution with SQL query: {}", sqlQuery);
            ResponseEntity<String> response = restTemplate.exchange(
                SUBMIT_WEBHOOK_URL,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            if (response.getStatusCode().is2xxSuccessful()) {
                logger.info("Solution submitted successfully. Response: {}", response.getBody());
            } else {
                logger.error("Solution submission failed with status: {}", response.getStatusCode());
            }
        } catch (Exception e) {
            logger.error("Error submitting solution: ", e);
        }
    }
}