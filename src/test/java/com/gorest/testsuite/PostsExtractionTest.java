package com.gorest.testsuite;

import com.gorest.testbase.TestBase;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.rest.SerenityRest;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.List;

public class PostsExtractionTest {
    static ValidatableResponse response;

    @BeforeClass

    public static void intIt() {
        response = RestAssured.given()
                .when()
                .get("https://gorest.co.in/public/v2/posts?page=1&per_page=25")
                .then()
                .statusCode(200);
    }


    @Test
    public void test001() {
        // Extract the title
        List<String> titles = response.extract().path("title");
        System.out.println("All Titles : " + titles);
    }

    @Test
    public void test002() {


        // 2. Extract the total number of records
        List<Integer> ids = response.extract().path("id");
        System.out.println("Total number of records : " + ids.size());
    }

    @Test
    public void test003() {
        // 3. Extract the body of 15th record (index starts from 0)
        String fifteenthBody = response.extract().path("body[14]");
        System.out.println("Body of 15th record : " + fifteenthBody);
    }

    @Test
    public void test004() {
        // 4. Extract the user_id of all the records
        List<Integer> userIds = response.extract().path("user_id");
        System.out.println("User IDs of all records : " + userIds);
    }

    @Test
    public void test005() {

        // 5. Extract the title of all the records
        List<String> allTitles = response.extract().path("title");
        System.out.println("Titles of all records : " + allTitles);
    }

    @Test
    public void test006() {

        // 6. Extract the title of all records whose user_id = 5914200
        List<String> titlesByUserId = response.extract().path("findAll { it.user_id == 5914200 }.title");
        System.out.println("Titles with user_id 5914200 : " + titlesByUserId);
    }

    @Test
    public void test007() {

        // 7. Extract the body of all records whose id = 93957
        List<String> bodiesById = response.extract().path("findAll { it.id == 93957 }.body");
        System.out.println("Bodies with id 93957 : " + bodiesById);

    }

}

