package com.mahadsiddiqui.listeners;

import io.qameta.allure.listener.TestLifecycleListener;
import io.qameta.allure.model.TestResult;
import io.qameta.allure.model.StepResult;
import io.qameta.allure.model.Attachment;

/**
 * Allure listener for enhanced test reporting
 * Provides additional context and metadata for test results
 */
public class AllureListener implements TestLifecycleListener {
    
    @Override
    public void beforeTestStart(TestResult result) {
        // Add environment information
        result.setDescription("API Testing Automation - " + result.getName());
        
        // Add labels for better categorization
        result.getLabels().add(new io.qameta.allure.model.Label()
                .withName("feature")
                .withValue("API Testing"));
        
        result.getLabels().add(new io.qameta.allure.model.Label()
                .withName("story")
                .withValue("REST API Validation"));
        
        result.getLabels().add(new io.qameta.allure.model.Label()
                .withName("severity")
                .withValue("critical"));
    }
    
    @Override
    public void beforeTestStop(TestResult result) {
        // Add test execution metadata
        result.getLabels().add(new io.qameta.allure.model.Label()
                .withName("testType")
                .withValue("API"));
        
        result.getLabels().add(new io.qameta.allure.model.Label()
                .withName("framework")
                .withValue("REST Assured + TestNG"));
    }
    
    @Override
    public void beforeStepStart(StepResult result) {
        // Add step timing information
        result.setStart(System.currentTimeMillis());
    }
    
    @Override
    public void afterStepStop(StepResult result) {
        // Calculate step duration
        result.setStop(System.currentTimeMillis());
    }
}
