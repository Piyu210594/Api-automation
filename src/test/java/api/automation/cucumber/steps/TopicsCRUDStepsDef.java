package api.automation.cucumber.steps;

import api.automation.topicinfo.TopicSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;

public class TopicsCRUDStepsDef {

    static ValidatableResponse response;

    @Steps
    TopicSteps steps;


    @Given("the API is reachable")
    public void theAPIIsReachable() {

    }

    @When("I create a new topic by providing information title {string} body {string} and uerId {string}")
    public void iCreateANewTopicByProvidingInformationTitleBodyAndUerId(String title, String body, String userId) {
       response = steps.createStudent(title,body,userId);
        String prettyJson = response.extract().jsonPath().prettify();
        System.out.println("Pretty JSON:\n" + prettyJson);
    }

    @Then("the topic should be created successfully and I capture its ID")
    public void theTopicShouldBeCreatedSuccessfullyAndICaptureItsID() {
        steps.validateTopicCreatedSuccessfully(response);
    }

    @And("I retrieve the newly created topic using the captured ID")
    public void iRetrieveTheNewlyCreatedTopicUsingTheCapturedID() {
        steps.getDetailsInfoById();
    }

    @When("I update the previously created topic by updating information title {string} body {string} and uerId {string}")
    public void iUpdateThePreviouslyCreatedTopicByUpdatingInformationTitleBodyAndUerId(String title, String body, String userId) {
        response = steps.updateDetailsInfoById(title,body,userId);
    }

    @Then("the topic should be updated successfully")
    public void theTopicShouldBeUpdatedSuccessfully() {
        steps.validateTopicUpdatedSuccessfully(response);
    }

    @When("I delete the updated topic using its ID")
    public void iDeleteTheUpdatedTopicUsingItsID() {
        steps.deleteTopic();
    }

    @Then("the topic should be deleted successfully")
    public void theTopicShouldBeDeletedSuccessfully() {

    }


}
