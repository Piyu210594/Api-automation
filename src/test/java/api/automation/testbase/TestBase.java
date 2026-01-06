package api.automation.testbase;

import api.automation.constant.Path;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        RestAssured.basePath = Path.base;

    }

}