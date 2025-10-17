Feature: Calculator operations

  Scenario: Add two numbers
    Given I have a calculator
    When I add 5 and 3
    Then the result should be 8

  Scenario: Subtract two numbers
    Given I have a calculator
    When I subtract 10 and 4
    Then the result should be 6

  Scenario: Multiply two numbers
    Given I have a calculator
    When I multiply 6 and 7
    Then the result should be 42

  Scenario: Divide two numbers
    Given I have a calculator
    When I divide 20 by 5
    Then the result should be 4
