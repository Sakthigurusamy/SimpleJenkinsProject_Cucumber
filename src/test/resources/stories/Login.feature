Feature: Login Functionality
  Scenario: Able to Login into Portal successfully
    Given application is up and running
    When user enters username and password
    Then homepage of the application should be displayed
