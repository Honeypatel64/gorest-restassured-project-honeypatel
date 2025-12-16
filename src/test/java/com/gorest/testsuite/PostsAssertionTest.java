package com.gorest.testsuite;

import com.gorest.testbase.TestBase;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.rest.SerenityRest;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.hamcrest.Matchers.*;

public class PostsAssertionTest {
    static ValidatableResponse response;

    @BeforeClass

    public static void intIt(){
        response = RestAssured.given()
                .when()
                .get("https://gorest.co.in/public/v2/posts?page=1&per_page=25")
                .then()
                .statusCode(200);
    }


    @Test
    public void test001() {
        // Verify total record is 20
        response.body("$.size()", equalTo(25));
    }

        @Test
                public void test002() {
            // Verify title of id = 93997
            response.body("$.find{it.id == 93997}.title", equalTo("Demitto conqueror atavus argumentum corrupti cohaero libero."));
        }
        @Test
        public void test003() {
            // Check single user_id in array list
            response.body("user_id", hasItem(5914249));
        }
        @Test
        public void test004() {

            // Check multiple user_ids in array list
            response.body("user_id", hasItems(5914243, 5914202, 5914199));
        }
    @Test
    public void test005() {

        // Verify body of user_id = 5914197
        response.body("find { it.user_id == 5914197 }.body", equalTo("Desidero vorax adsum. Non confero clarus. Velut defessus acceptus. Alioqui dignissimos alter. Tracto vel sordeo. Vulpes curso tollo. Villa usus vos. Terreo vos curtus. Condico correptius praesentium. Curatio deripio attero. Tempus creptio tumultus. Adhuc consequatur undique. Adaugeo terminatio antiquus. Stultus ex temptatio. Autus acerbitas civitas. Comptus terminatio tertius. Utpote fugit voluptas. Sequi adulescens caecus."));

    }
}
