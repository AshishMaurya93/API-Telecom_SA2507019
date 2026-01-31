package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected static String token;
    protected static String token2;
    protected static String contactId;

    protected static String userEmail;
    protected static String userEmail1;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI =
                "https://thinking-tester-contact-list.herokuapp.com";
    }
}
