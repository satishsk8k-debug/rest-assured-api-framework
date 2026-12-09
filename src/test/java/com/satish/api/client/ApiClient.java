package com.satish.api.client;

import com.satish.api.spec.SpecificationFactory;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

/** Reusable HTTP client; endpoint-specific test intent remains in test classes. */
public class ApiClient {
    private final RequestSpecification spec;

    public ApiClient() { this.spec = SpecificationFactory.requestSpec(); }

    public Response get(String path) {
        return given().spec(spec).when().get(path).then().extract().response();
    }
    public Response get(String path, Map<String, ?> queryParams) {
        return given().spec(spec).queryParams(queryParams).when().get(path).then().extract().response();
    }
    public Response postForm(String path, Map<String, ?> formParams) {
        return given().spec(spec).formParams(formParams).when().post(path).then().extract().response();
    }
    public Response putForm(String path, Map<String, ?> formParams) {
        return given().spec(spec).formParams(formParams).when().put(path).then().extract().response();
    }
    public Response deleteForm(String path, Map<String, ?> formParams) {
        return given().spec(spec).formParams(formParams).when().delete(path).then().extract().response();
    }
    public Response postFormWithoutParams(String path) {
        return given().spec(spec).when().post(path).then().extract().response();
    }
}
