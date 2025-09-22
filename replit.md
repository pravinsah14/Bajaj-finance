# Bajaj Finserv Health - Webhook Challenge

## Overview

This is a Spring Boot backend application created for the Bajaj Finserv Health Java coding challenge. The application automatically executes a webhook generation flow on startup, solves SQL problems based on registration number logic, and submits solutions using JWT authentication.

**Challenge Status**: ✅ COMPLETED - Application successfully runs the entire webhook flow and receives success response from the API.

## User Preferences

Preferred communication style: Simple, everyday language.

## System Architecture

### Backend Architecture
- **Framework**: Spring Boot 2.7.14 with embedded Tomcat
- **Language**: Java 11+ (using GraalVM 22.3)
- **Build Tool**: Maven
- **Port**: 5000 (configured for Replit environment)
- **Execution**: CommandLineRunner implementation for automatic startup execution

### Core Components
- **WebhookChallengeApplication**: Main Spring Boot application class
- **WebhookService**: Core service implementing CommandLineRunner for automatic execution
- **Model Classes**: WebhookRequest, WebhookResponse, SubmissionRequest for API communication
- **RestTemplate**: Used for HTTP API interactions

### Application Flow
1. **Startup**: Application starts and automatically executes webhook challenge
2. **Webhook Generation**: POST request to generate webhook with user details
3. **Question Selection**: Determines SQL question based on registration number (odd/even)
4. **Solution Submission**: Submits SQL query solution using JWT token authentication

## Configuration

### Application Properties
- Server port: 5000
- Logging level: INFO for application, DEBUG for REST client
- No external database required

### API Endpoints Used
- **Generate Webhook**: `https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA`
- **Submit Solution**: `https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA`

### User Data (Hardcoded for Challenge)
- Name: "John Doe"
- Registration Number: "REG12347"
- Email: "john@example.com"

## External Dependencies

### Runtime Dependencies
- Spring Boot Starter Web
- Spring Boot Starter WebFlux (for WebClient option)
- Jackson for JSON processing
- Spring Boot Logging

### Build Dependencies
- Maven Spring Boot Plugin
- Java GraalVM 22.3

## Deployment

### JAR File
- **Location**: `target/webhook-challenge-1.0.0.jar`
- **Size**: ~25MB (includes all dependencies)
- **Execution**: `java -jar webhook-challenge-1.0.0.jar`

### Workflow Configuration
- **Name**: Spring Boot App
- **Command**: `mvn spring-boot:run`
- **Output Type**: Console
- **Status**: ✅ Running successfully

## Challenge Results

### Execution Log Summary
- ✅ Application started successfully on port 5000
- ✅ Webhook generation API call succeeded (HTTP 200 OK)
- ✅ Registration number logic worked correctly (REG12347 → 47 → odd → Question 1)
- ✅ SQL solution submitted successfully with JWT authentication
- ✅ Received success response: `{"success":true,"message":"Webhook processed successfully"}`

### Performance
- **Startup Time**: ~1.3 seconds
- **Total Execution Time**: ~2 seconds for complete webhook flow
- **Memory Usage**: Standard Spring Boot application footprint