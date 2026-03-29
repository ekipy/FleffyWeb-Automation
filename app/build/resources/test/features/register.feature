Feature: Created User

Scenario: User successfully Created Account
    Given user access the website
    When user click Button Coba Gratis
    And Register Page will be display
    And user fill all field
    And user click button Daftar
    Then Message successfully created account will be display

@RegisterValidation
Scenario: Check Validation on all field
    Given user access the website
    When user click Button Coba Gratis
    And Register Page will be display
    And user click button Daftar
    Then all error message are displayed