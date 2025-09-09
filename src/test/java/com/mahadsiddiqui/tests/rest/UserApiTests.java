package com.mahadsiddiqui.tests.rest;

import com.mahadsiddiqui.api.clients.UserApiClient;
import com.mahadsiddiqui.api.models.User;
import com.mahadsiddiqui.config.TestConfig;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Comprehensive API tests for User endpoints
 * Demonstrates various testing scenarios and best practices
 */
@Epic("User Management API")
@Feature("User CRUD Operations")
public class UserApiTests {
    
    private UserApiClient userApiClient;
    
    @BeforeClass
    public void setup() {
        userApiClient = new UserApiClient();
    }
    
    @Test(description = "Get all users and validate response")
    @Story("Get All Users")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify that all users can be retrieved successfully")
    public void testGetAllUsers() {
        // Given
        // When
        Response response = userApiClient.getAllUsers();
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        Assert.assertTrue(response.getTime() < 5000, "Response time should be less than 5 seconds");
        
        List<User> users = userApiClient.getResponseAsUserList(response);
        Assert.assertFalse(users.isEmpty(), "Users list should not be empty");
        Assert.assertTrue(users.size() > 0, "Should return at least one user");
        
        // Validate first user structure
        User firstUser = users.get(0);
        Assert.assertNotNull(firstUser.getId(), "User ID should not be null");
        Assert.assertNotNull(firstUser.getName(), "User name should not be null");
        Assert.assertNotNull(firstUser.getEmail(), "User email should not be null");
    }
    
    @Test(description = "Get user by valid ID")
    @Story("Get User by ID")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify that a specific user can be retrieved by ID")
    public void testGetUserById() {
        // Given
        int userId = 1;
        
        // When
        Response response = userApiClient.getUserById(userId);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        User user = userApiClient.getResponseAsUser(response);
        Assert.assertEquals(user.getId(), userId, "User ID should match requested ID");
        Assert.assertNotNull(user.getName(), "User name should not be null");
        Assert.assertNotNull(user.getEmail(), "User email should not be null");
        Assert.assertNotNull(user.getUsername(), "Username should not be null");
    }
    
    @Test(description = "Get user by invalid ID")
    @Story("Get User by ID")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify error handling for invalid user ID")
    public void testGetUserByInvalidId() {
        // Given
        int invalidUserId = 999999;
        
        // When
        Response response = userApiClient.getUserById(invalidUserId);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 404, "Status code should be 404 for invalid ID");
    }
    
    @Test(description = "Create a new user")
    @Story("Create User")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify that a new user can be created successfully")
    public void testCreateUser() {
        // Given
        User newUser = new User();
        newUser.setName("Mahad Siddiqui");
        newUser.setUsername("mahad28");
        newUser.setEmail("mahadsiddiqui@gmail.com");
        newUser.setPhone("+60-10-2672916");
        newUser.setWebsite("https://github.com/Mahad28");
        
        // When
        Response response = userApiClient.createUser(newUser);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 201, "Status code should be 201 for created user");
        
        User createdUser = userApiClient.getResponseAsUser(response);
        Assert.assertEquals(createdUser.getName(), newUser.getName(), "User name should match");
        Assert.assertEquals(createdUser.getUsername(), newUser.getUsername(), "Username should match");
        Assert.assertEquals(createdUser.getEmail(), newUser.getEmail(), "Email should match");
        Assert.assertNotNull(createdUser.getId(), "Created user should have an ID");
    }
    
    @Test(description = "Update an existing user")
    @Story("Update User")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify that an existing user can be updated")
    public void testUpdateUser() {
        // Given
        int userId = 1;
        User updatedUser = new User();
        updatedUser.setName("Updated Mahad Siddiqui");
        updatedUser.setUsername("updated_mahad28");
        updatedUser.setEmail("updated.mahadsiddiqui@gmail.com");
        
        // When
        Response response = userApiClient.updateUser(userId, updatedUser);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200 for updated user");
        
        User user = userApiClient.getResponseAsUser(response);
        Assert.assertEquals(user.getId(), userId, "User ID should remain the same");
        Assert.assertEquals(user.getName(), updatedUser.getName(), "User name should be updated");
        Assert.assertEquals(user.getUsername(), updatedUser.getUsername(), "Username should be updated");
        Assert.assertEquals(user.getEmail(), updatedUser.getEmail(), "Email should be updated");
    }
    
    @Test(description = "Partially update a user")
    @Story("Update User")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify that a user can be partially updated using PATCH")
    public void testPatchUser() {
        // Given
        int userId = 1;
        User partialUser = new User();
        partialUser.setName("Patched Mahad Siddiqui");
        
        // When
        Response response = userApiClient.patchUser(userId, partialUser);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200 for patched user");
        
        User user = userApiClient.getResponseAsUser(response);
        Assert.assertEquals(user.getId(), userId, "User ID should remain the same");
        Assert.assertEquals(user.getName(), partialUser.getName(), "User name should be updated");
    }
    
    @Test(description = "Delete a user")
    @Story("Delete User")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify that a user can be deleted")
    public void testDeleteUser() {
        // Given
        int userId = 1;
        
        // When
        Response response = userApiClient.deleteUser(userId);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200 for deleted user");
    }
    
    @Test(description = "Search users by name")
    @Story("Search Users")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify that users can be searched by name")
    public void testSearchUsersByName() {
        // Given
        String searchName = "Leanne";
        
        // When
        Response response = userApiClient.searchUsersByName(searchName);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        List<User> users = userApiClient.getResponseAsUserList(response);
        Assert.assertFalse(users.isEmpty(), "Search should return results");
        
        // Verify that returned users contain the search term
        boolean found = users.stream()
                .anyMatch(user -> user.getName().toLowerCase().contains(searchName.toLowerCase()));
        Assert.assertTrue(found, "At least one user should contain the search term");
    }
    
    @Test(description = "Get users with pagination")
    @Story("Pagination")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify that users can be retrieved with pagination")
    public void testGetUsersWithPagination() {
        // Given
        int page = 1;
        int limit = 5;
        
        // When
        Response response = userApiClient.getUsersWithPagination(page, limit);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        List<User> users = userApiClient.getResponseAsUserList(response);
        Assert.assertTrue(users.size() <= limit, "Number of users should not exceed limit");
    }
    
    @Test(description = "Validate response time performance")
    @Story("Performance")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify that API response time is within acceptable limits")
    public void testResponseTimePerformance() {
        // Given
        long maxResponseTime = 3000; // 3 seconds
        
        // When
        Response response = userApiClient.getAllUsers();
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        Assert.assertTrue(userApiClient.validateResponseTime(response, maxResponseTime), 
                "Response time should be within " + maxResponseTime + "ms");
    }
    
    @Test(description = "Validate JSON schema")
    @Story("Data Validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify that response follows expected JSON schema")
    public void testJsonSchemaValidation() {
        // Given
        int userId = 1;
        
        // When
        Response response = userApiClient.getUserById(userId);
        
        // Then
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        // Validate required fields are present
        User user = userApiClient.getResponseAsUser(response);
        Assert.assertNotNull(user.getId(), "ID field should be present");
        Assert.assertNotNull(user.getName(), "Name field should be present");
        Assert.assertNotNull(user.getUsername(), "Username field should be present");
        Assert.assertNotNull(user.getEmail(), "Email field should be present");
        
        // Validate email format
        Assert.assertTrue(user.getEmail().contains("@"), "Email should contain @ symbol");
        Assert.assertTrue(user.getEmail().contains("."), "Email should contain domain");
    }
}
