@IntraPaymentFlow

Feature: user able to create the transaction without biometric scenario-Bank Transfer(KAF DB Bank)

  Scenario Outline: Verify the bank transfer flow to KDB Account is successful
    Given the user enters the PIN and landing to the Dashboard
    And  the user checks the Available Balance
    When the user initiates a Bank Transfer for <amount>
    And verify the input details in bank transfer screen
    And the user selects KAF DB Account from the account dropdown
    And the user enter the All Details in Bank Transfer Screen and enter the AccountNo <accountNo> and <ref1> and <ref2>
    And the user click on continue
    And the user validates the transfer details on the Review Page
    And the user clicks Approve and verify the Transaction
    And the user landing the transaction status screen
    And the user validates the transfer details on the confirmation Screen
    And the user click on done button
    And the user check the transaction history

    @MP19-T736
    Examples:
      | amount | accountNo  | ref1 | ref2 |
      | 0.01   | 1400001622 | Sit1 |Sit2  |


