Feature: CRUD operations on Topic API
@smoke
  Scenario Outline: End-to-end validation of Create, Read, Update, and Delete operations
    Given the API is reachable
    When I create a new topic by providing information title "<title>" body "<body>" and uerId "<userId>"
    Then the topic should be created successfully and I capture its ID
    And I retrieve the newly created topic using the captured ID
    When I update the previously created topic by updating information title "<title>" body "<body>" and uerId "<userId>"
    Then the topic should be updated successfully
    When I delete the updated topic using its ID
#    Then the topic should be deleted successfully
    Examples:
      | title          | body                             | userId |
      | Sample Topic 1 | This is a test topic description | 1234    |
#      | Sample Topic 2 | CRUD operations validation       | 290    |
#      | Sample Topic 3 | API automation test data         | 334    |



