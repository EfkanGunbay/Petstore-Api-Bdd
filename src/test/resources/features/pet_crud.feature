Feature: Pet API CRUD with schema validation
  @positive
  Scenario: Create -> Get -> Update -> Find -> Delete
    Given a new pet named "fluffy" with status "available"
    When I get the pet by id
    And I update the pet name to "fluffy-upd" and status to "sold"
    And I can find the pet by status "sold"
    Then I delete the pet and verify it is gone

  @negative
  Scenario: Non-existing get and invalid create
    When I get a pet with non-existing id 999999999999
    And I create a pet with missing mandatory fields
    Then responses should meet negative expectations
