package com.mahadsiddiqui.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;
import io.qameta.allure.Allure;

/**
 * TestNG listener for enhanced test reporting and logging
 * Integrates with Allure reporting framework
 */
public class TestListener implements ITestListener {
    
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Starting test: " + result.getMethod().getMethodName());
        Allure.step("Starting test: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test passed: " + result.getMethod().getMethodName());
        Allure.step("Test passed: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test failed: " + result.getMethod().getMethodName());
        System.out.println("Failure reason: " + result.getThrowable().getMessage());
        
        Allure.step("Test failed: " + result.getMethod().getMethodName());
        Allure.addAttachment("Error Details", result.getThrowable().getMessage());
        
        // Add screenshot if available
        if (result.getAttribute("screenshot") != null) {
            Allure.addAttachment("Screenshot", "image/png", 
                (byte[]) result.getAttribute("screenshot"));
        }
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped: " + result.getMethod().getMethodName());
        Allure.step("Test skipped: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onStart(ITestContext context) {
        System.out.println("Starting test suite: " + context.getName());
        Allure.step("Starting test suite: " + context.getName());
    }
    
    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Finished test suite: " + context.getName());
        Allure.step("Finished test suite: " + context.getName());
    }
}
