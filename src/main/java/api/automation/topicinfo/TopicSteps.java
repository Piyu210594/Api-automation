package api.automation.topicinfo;

import api.automation.constant.EndPoints;
import api.automation.models.TopicsPojo;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.rest.SerenityRest;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;

public class TopicSteps {
    private int newTopicID = 100;

    @Step("Creating topic with title: {0}, body: {1}, userId:{2}")
    public ValidatableResponse createStudent(String title, String body, String userId) {
        int id = Integer.parseInt(userId);
        TopicsPojo topicsPojo = new TopicsPojo();
        topicsPojo.setTitle(title);
        topicsPojo.setBody(body);
        topicsPojo.setUserId(id);

        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .when()
                .body(topicsPojo)
                .post()
                .then()
                .log().all().statusCode(201);
    }

    @Step("Validating response and storing the ID for further validation")
    public void validateTopicCreatedSuccessfully(ValidatableResponse response) {
        // Try to get 'id' from root
        Integer id = response.extract().jsonPath().getInt("id");

        // Validate ID is not null
        assertThat("ID should not be null in the response", id, notNullValue());

        // Store in Serenity session for later use
        Serenity.setSessionVariable("topicId").to(id);
        System.out.println("ID stored in Serenity session: " + id);
    }

    @Step("Getting the Information with Id:{0} ")
    public void getDetailsInfoById() {
        // Retrieve topicId from Serenity session
        int topicIdFromSession = Serenity.sessionVariableCalled("topicId");
        SerenityRest.given()
                .pathParam("id", newTopicID)
                .when()
                .get(EndPoints.GET_DETAILS_BY_ID)
                .then().statusCode(200);
    }

    @Step("update the Information with Id:{0} ")
    public ValidatableResponse updateDetailsInfoById(String title, String body, String userId) {
            int id = Integer.parseInt(userId);
            int topicIdFromSession = Serenity.sessionVariableCalled("topicId");

            String updatedTitle = title + "new"; // add "new" to title dynamically
            TopicsPojo topicsPojo = new TopicsPojo();
            topicsPojo.setTitle(updatedTitle);
            topicsPojo.setBody(body);
            topicsPojo.setUserId(id);

            System.out.println("----------------Inside Update Step--------------------");

            return SerenityRest.given()
                    .contentType("application/json")
                    .pathParam("id", newTopicID)     // matches /posts/{id}
                    .body(topicsPojo)
                    .put(EndPoints.PUT_DETAILS_BY_ID)        // should be /posts/{id}
                    .then()
                    .log().all()
                    .statusCode(200);
    }

        @Step("Validating updated response")
    public void validateTopicUpdatedSuccessfully(ValidatableResponse response) {


        // Try to get 'id' from root
        String title = response.extract().jsonPath().getString("title");

        // Validate that title contains "new"
        assertThat("Title should contain 'new'", title, containsString("new"));

        System.out.println("Title validation passed: " + title);

    }
    @Step("Deleting the topic with ID")
    public ValidatableResponse deleteTopic( ) {
        return SerenityRest.given()
                .pathParam("id", newTopicID)
                .when()
                .delete(EndPoints.DELETE_DETAILS_BY_ID)
                .then();
    }

}
