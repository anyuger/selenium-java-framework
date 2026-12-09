package com.anton.qa.base;

import com.anton.qa.utils.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

/**
 * Parent class for all API tests.
 * Builds a shared request specification (base URL and JSON content type)
 * once per test class. Unlike BaseTest, it starts no browser.
 */
public abstract class BaseApiTest
{
    protected RequestSpecification spec;

    /**
     * Creates the request specification shared by all tests in the class.
     */
    @BeforeClass(alwaysRun = true)
    public void setUpApi()
    {
        spec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.apiBaseUrl())
                .setContentType(ContentType.JSON)
                .build();
    }
}
