package com.gorest.testsuite;

import com.gorest.testbase.TestBase;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.rest.SerenityRest;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.List;

public class UserExtractionTest {
    static ValidatableResponse response;

    @BeforeClass

    public static void intIt(){
        response = RestAssured.given()
                .when()
                .get("https://gorest.co.in/public/v2/users?page=1&per_page=25")
                .then()
                .statusCode(200);
    }

    @Test
    public void test001() {
        //Extract the all Ids
        List<Integer> id = response.extract().path("id");
        System.out.println("All Ids : " + id);
    }
    @Test
    public void test002() {

        // 2. Extract all Names
        List<String> names = response.extract().path("name");
        System.out.println("All Names : " + names);
    }
    @Test
    public void test003() {

        // 3. Extract the name of 5th object (index starts from 0)
        String fifthName = response.extract().path("name[4]");
        System.out.println("Name of 5th object : " + fifthName);
    }
    @Test
    public void test004() {

        // 4. Extract names of all objects whose status = inactive
        List<String> inactiveNames = response.extract().path("findAll { it.status == 'inactive' }.name");
        System.out.println("Names with inactive status : " + inactiveNames);
    }
    @Test
    public void test005() {

        // 5. Extract gender of all objects whose status = active
        List<String> activeGenders = response.extract().path("findAll { it.status == 'active' }.gender");
        System.out.println("Genders with active status : " + activeGenders);
    }
    @Test
    public void test006() {

        // 6. Print names of objects whose gender = female
        List<String> femaleNames = response.extract().path("findAll { it.gender == 'female' }.name");
        System.out.println("Names with female gender : " + femaleNames);
    }
    @Test
    public void test007() {

        // 7. Get all emails where status = inactive
        List<String> inactiveEmails = response.extract().path("findAll { it.status == 'inactive' }.email");
        System.out.println("Emails with inactive status : " + inactiveEmails);
    }
    @Test
    public void test008() {

        // 8. Get IDs where gender = male
        List<Integer> maleIds = response.extract().path("findAll { it.gender == 'male' }.id");
        System.out.println("IDs with male gender : " + maleIds);

    }
    @Test
    public void test009() {
        // 9. Get all status
        List<String> allStatuses = response.extract().path("status");
        System.out.println("All Statuses : " + allStatuses);
    }
    @Test
    public void test010() {

        // 10. Get email where name = Lal Dwivedi
        List<String> lalEmails = response.extract().path("findAll { it.name == 'Lal Dwivedi' }.email");
        System.out.println("Emails with name Lal Dwivedi : " + lalEmails);
    }
    @Test
    public void test011() {

        // 11. Get gender of id = 5914189
        List<String> genderById = response.extract().path("findAll { it.id == 5914189 }.gender");
        System.out.println("Gender with ID 5914189 : " + genderById);
    }
 }
