package com.gorest.testsuite;

import com.gorest.testbase.TestBase;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.rest.SerenityRest;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.hamcrest.Matchers.*;

public class UserAssertionTest {

    static ValidatableResponse response;

    @BeforeClass

    public static void intIt() {
        response = RestAssured.given()
                .when()
                .get("https://gorest.co.in/public/v2/users?page=1&per_page=20")
                .then()
                .statusCode(200);

    }

    @Test
    public void test001() {
        response.body("$.size()", equalTo(20));
    }

    @Test
    public void test002() {
        response.body("$.find{it.id == 5914197}.name", equalTo("”Bhilangana Dhawan”"));
    }

    @Test
    public void test003() {
        response.body("$.name", hasItem("Dev Bhattacharya"));
    }

    @Test
    public void test004() {

        response.body("name", hasItems("Usha Kaul Esq.", "Akshita Mishra", "Chetanaanand Reddy"));
    }

    @Test
    public void test005() {
        response.body("find { it.id == 5914185 }.email", equalTo("tandon_iv_aanandinii@prosacco.example"));
    }

    @Test
    public void test006() {
        response.body("find { it.name == 'Amaresh Rana' }.status", equalTo("active"));
    }

    @Test
    public void test007() {
        response.body("find { it.name == 'Dhanalakshmi Pothuvaal' }.gender", equalTo("male"));


    }
}
