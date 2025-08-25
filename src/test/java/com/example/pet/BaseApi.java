package com.example.pet;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;
public class BaseApi {
  public static final String BASE_URL = System.getProperty("BASE_URL", "https://petstore.swagger.io/v2");
  public static final long SLA_MS = Long.parseLong(System.getProperty("SLA_MS", "2500"));
  public static RequestSpecification spec(){ return new RequestSpecBuilder().setBaseUri(BASE_URL).setContentType(ContentType.JSON).build(); }
  public static RequestSpecification givenSpec(){ return given().spec(spec()); }
}