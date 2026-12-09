package com.anton.qa.tests;

import com.anton.qa.base.BaseApiTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

/**
 * API tests for the /posts endpoint of JSONPlaceholder.
 */
public class PostsApiTest extends BaseApiTest
{
    private static final String POSTS = "/posts";

    /**
     * Verifies that an existing post is returned with the expected fields.
     */
    @Test(groups = {"sanity", "regression"})
    public void getPostReturnsPost()
    {
        given()
                .spec(spec)
        .when()
                .get(POSTS + "/1")
        .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1));
    }

    /**
     * Verifies that creating a post returns 201 and echoes the sent data.
     */
    @Test(groups = "regression")
    public void createPostReturnsCreatePost()
    {
        final String requestBody = """
                {
                 "title": "Test post",
                 "body": "Created by an automated test",
                 "userId": 1
                 }
                """;

        given()
                .spec(spec)
                .body(requestBody)
        .when()
                .post(POSTS)
        .then()
                .log().ifValidationFails()
                .statusCode(201)
                .body("title", equalTo("Test post"))
                .body("id", notNullValue());
    }

    /**
     * Verifies that requesting a post that does not exist returns 404.
     */
    @Test(groups = "regression")
    public void missingPostReturns404()
    {
        given()
                .spec(spec)
        .when()
                .get(POSTS + "/9999")
        .then()
                .log().ifValidationFails()
                .statusCode(404);
    }
}
