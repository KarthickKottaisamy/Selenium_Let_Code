Feature: Book Cart Application - User Authentication
  As a user of the book cart application
  I want to be able to log in with my credentials
  So that I can access my account

  Background:
    Given the user is on the Book Cart login page

  Scenario Outline: Login attempt with various credentials
    When the user enters the username "<username>" and password "<password>"
    And clicks the login button
    Then the login attempt should result in a "<expected_status>"

    Examples:
      | username      | password    | expected_status |
      | karthickmaari | LoneWolf@98 | success         |
      | jsg           | panda       | failure         |