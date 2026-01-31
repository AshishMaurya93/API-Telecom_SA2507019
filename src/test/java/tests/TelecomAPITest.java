package tests;

import base.BaseTest;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class TelecomAPITest extends BaseTest {

    @Test(priority = 1)
    public void T01_AddNewUser() {
        userEmail = "ashish" + System.currentTimeMillis() + "@gmail.com";

        token =
        given()
            .contentType(ContentType.JSON)
            .body("""
                {
                  "firstName": "Ashish",
                  "lastName": "Maurya",
                  "email": "%s",
                  "password": "test123"
                }
                """.formatted(userEmail))
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .extract().path("token");
    }

    @Test(priority = 2)
    public void T02_GetUserDetails() {
        given()
            .header("Authorization", "Bearer " + token)
        .when()
            .get("/users/me")
        .then()
            .statusCode(200);
    }

    @Test(priority = 3)
    public void T03_UpdateUser() {
        userEmail1 = "abhishek" + System.currentTimeMillis() + "@gmail.com";

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body("""
                {
                  "firstName": "Abhishek",
                  "lastName": "Kumar",
                  "email": "%s",
                  "password": "test567"
                }
                """.formatted(userEmail1))
        .when()
            .patch("/users/me")
        .then()
            .statusCode(200);
    }

    @Test(priority = 4)
    public void T04_UserLogin() {
        token2 =
        given()
            .contentType(ContentType.JSON)
            .body("""
                {
                  "email": "%s",
                  "password": "test567"
                }
                """.formatted(userEmail1))
        .when()
            .post("/users/login")
        .then()
            .statusCode(200)
            .extract().path("token");
    }

    @Test(priority = 5)
    public void T05_AddContact() {
        contactId =
        given()
            .header("Authorization", "Bearer " + token2)
            .contentType(ContentType.JSON)
            .body("""
                {
                  "firstName": "Ashish",
                  "lastName": "Maurya",
                  "birthdate": "1993-08-10",
                  "email": "%s",
                  "phone": "9905555558",
                  "street1": "1 Main St.",
                  "street2": "Apartment A",
                  "city": "New Delhi",
                  "stateProvince": "DL",
                  "postalCode": "110092",
                  "country": "India"
                }
                """.formatted(userEmail1))
        .when()
            .post("/contacts")
        .then()
            .statusCode(201)
            .extract().path("_id");
    }

    @Test(priority = 6)
    public void T06_GetContactList() {
        given()
            .header("Authorization", "Bearer " + token2)
        .when()
            .get("/contacts")
        .then()
            .statusCode(200);
    }

    @Test(priority = 7)
    public void T07_GetContact() {
        given()
            .header("Authorization", "Bearer " + token2)
        .when()
            .get("/contacts/" + contactId)
        .then()
            .statusCode(200);
    }

    @Test(priority = 8)
    public void T08_UpdateContact_Full() {
        userEmail1 = "anya" + System.currentTimeMillis() + "@gmail.com";

        given()
            .header("Authorization", "Bearer " + token2)
            .contentType(ContentType.JSON)
            .body("""
                {
                  "firstName": "Anya",
                  "lastName": "Gupta",
                  "birthdate": "1992-02-02",
                  "email": "%s",
                  "phone": "8005554242",
                  "street1": "13 School St.",
                  "street2": "Apt. 5",
                  "city": "Noida",
                  "stateProvince": "UP",
                  "postalCode": "110093",
                  "country": "India"
                }
                """.formatted(userEmail1))
        .when()
            .put("/contacts/" + contactId)
        .then()
            .statusCode(200)
            .body("email", equalTo(userEmail1));
    }

    @Test(priority = 9)
    public void T09_UpdateContact_Partial() {
        given()
            .header("Authorization", "Bearer " + token2)
            .contentType(ContentType.JSON)
            .body("""
                {
                  "firstName": "Nandani"
                }
                """)
        .when()
            .patch("/contacts/" + contactId)
        .then()
            .statusCode(200)
            .body("firstName", equalTo("Nandani"));
    }

    @Test(priority = 10)
    public void T10_LogoutUser() {
        given()
            .header("Authorization", "Bearer " + token2)
        .when()
            .post("/users/logout")
        .then()
            .statusCode(200);
    }
}
