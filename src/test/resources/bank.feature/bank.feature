Feature: ParaBank Banking Flows

  Background:
    Given a new customer registers with details:

      | firstName | lastName | street     | city | state | zipCode | phone     | ssn         | password |
      | Komal     | Thakare  | 42 MG Road | Pune | MH    | 411001  | 801064982 | 452-88-9012 | 1234     |

  Scenario: Login with correct password
    When the customer logs out and logs in with valid password
    Then the accounts overview is shown

  Scenario Outline: Transfer funds
    When the customer transfers "<amount>"
    Then the transfer is complete

    Examples:

      | amount |
      | 150    |
      | 500    |

  Scenario Outline: Login with wrong password
    When the customer logs out and uses wrong password "<badPassword>"
    Then a login error is shown

    Examples:

      | badPassword |
      | Wrong@111   |
      | BadPass999  |