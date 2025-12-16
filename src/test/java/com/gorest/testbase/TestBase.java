package com.gorest.testbase;

import com.gorest.constants.Path;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {
    @BeforeClass
    public static void setUp(){
        RestAssured.baseURI = "https://gorest.co.in/public/v2";
        //RestAssured.port = 8085;
        //RestAssured.basePath = Path.USERS;
    }
    @BeforeClass
    public static void setUpPosts(){
        RestAssured.baseURI = "https://gorest.co.in/public/v2";
        RestAssured.port = 8085;
        RestAssured.basePath = Path.POSTS;
    }
}
