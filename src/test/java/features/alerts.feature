Feature: Alert Handling Validation
  As a QA tester learning Selenium and Cucumber
  I want to practice handling JavaScript alerts
  So that I can validate alert interactions

  Background:
    Given the browser is launched
    And I navigate to the practice URL
    And I open the Alert Practice section

  Scenario: Accept alert popup successfully
    When I click the "Simple Alert" button
    Then a JavaScript alert appears with text "Hey! Welcome to LetCode"
    When I accept the alert
    Then the alert is dismissed

  Scenario: Verify page interaction is blocked when alert is displayed
    When I click the "Simple Alert" button
    Then a JavaScript alert appears with text "Hey! Welcome to LetCode"
    When I attempt to click the page background
    But the page click is blocked
    And the alert remains visible