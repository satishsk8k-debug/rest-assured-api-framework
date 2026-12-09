package com.satish.api.spec;

import com.satish.api.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.http.ContentType;
import java.time.Duration;

public final class SpecificationFactory {
    private SpecificationFactory() {}
    public static RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("baseUrl"))
                .setContentType(ContentType.URLENC)
                .setAccept(ContentType.JSON)
                .build();
    }
    public static ResponseSpecification commonResponseSpec() {
        return new ResponseSpecBuilder().build();
    }
}
