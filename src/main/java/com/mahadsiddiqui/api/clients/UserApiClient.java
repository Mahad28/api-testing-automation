package com.mahadsiddiqui.api.clients;

import com.mahadsiddiqui.api.models.User;
import com.mahadsiddiqui.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;

/**
 * API Client for User-related operations
 * Handles all HTTP requests for user endpoints
 */
public class UserApiClient {
    
    private static final String USERS_ENDPOINT = "/users";
    private static final String USER_BY_ID_ENDPOINT = "/users/{id}";
    
    private RequestSpecification requestSpec;
    
    public UserApiClient() {
        setupRequestSpecification();
    }
    
    /**
     * Setup base request specification
     */
    private void setupRequestSpecification() {
        requestSpec = RestAssured.given()
                .baseUri(TestConfig.getBaseUrl())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }
    
    /**
     * Get all users
     * @return Response object
     */
    public Response getAllUsers() {
        return requestSpec
                .when()
                .get(USERS_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Get user by ID
     * @param userId User ID
     * @return Response object
     */
    public Response getUserById(int userId) {
        return requestSpec
                .pathParam("id", userId)
                .when()
                .get(USER_BY_ID_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Create a new user
     * @param user User object
     * @return Response object
     */
    public Response createUser(User user) {
        return requestSpec
                .body(user)
                .when()
                .post(USERS_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Update an existing user
     * @param userId User ID
     * @param user Updated user object
     * @return Response object
     */
    public Response updateUser(int userId, User user) {
        return requestSpec
                .pathParam("id", userId)
                .body(user)
                .when()
                .put(USER_BY_ID_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Partially update a user
     * @param userId User ID
     * @param user Partial user object
     * @return Response object
     */
    public Response patchUser(int userId, User user) {
        return requestSpec
                .pathParam("id", userId)
                .body(user)
                .when()
                .patch(USER_BY_ID_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Delete a user
     * @param userId User ID
     * @return Response object
     */
    public Response deleteUser(int userId) {
        return requestSpec
                .pathParam("id", userId)
                .when()
                .delete(USER_BY_ID_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Get users with query parameters
     * @param params Query parameters
     * @return Response object
     */
    public Response getUsersWithParams(String params) {
        return requestSpec
                .queryParam("q", params)
                .when()
                .get(USERS_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Get users with pagination
     * @param page Page number
     * @param limit Items per page
     * @return Response object
     */
    public Response getUsersWithPagination(int page, int limit) {
        return requestSpec
                .queryParam("_page", page)
                .queryParam("_limit", limit)
                .when()
                .get(USERS_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Search users by name
     * @param name Name to search
     * @return Response object
     */
    public Response searchUsersByName(String name) {
        return requestSpec
                .queryParam("name_like", name)
                .when()
                .get(USERS_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Get users with custom headers
     * @param headers Custom headers
     * @return Response object
     */
    public Response getUsersWithHeaders(java.util.Map<String, String> headers) {
        RequestSpecification spec = requestSpec;
        for (java.util.Map.Entry<String, String> header : headers.entrySet()) {
            spec = spec.header(header.getKey(), header.getValue());
        }
        
        return spec
                .when()
                .get(USERS_ENDPOINT)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Validate response time
     * @param response Response object
     * @param maxTime Maximum allowed time in milliseconds
     * @return boolean indicating if response time is within limit
     */
    public boolean validateResponseTime(Response response, long maxTime) {
        return response.getTime() <= maxTime;
    }
    
    /**
     * Get response as User object
     * @param response Response object
     * @return User object
     */
    public User getResponseAsUser(Response response) {
        return response.as(User.class);
    }
    
    /**
     * Get response as List of Users
     * @param response Response object
     * @return List of User objects
     */
    public List<User> getResponseAsUserList(Response response) {
        return response.jsonPath().getList("", User.class);
    }
}
