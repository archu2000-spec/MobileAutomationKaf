@IntraPaymentFlow

Feature: Verify the bank transfer flow to KDB Account is successful when incorrect 6-digit PIN screen at 1st attempt

  Scenario Outline: Verify the bank transfer flow to KDB Account is successful when incorrect 6-digit PIN screen at 1st attempt
    Given the user enter the incorrect PIN and landing to the Dashboard
    And the user enter the incorrect PIN and landing to the Transfers Screen and enter the <amount>
    And verify the input details in bank transfer screen
    And the user selects KAF DB Account from the account dropdown
    And the user enter the All Details in Bank Transfer Screen and enter the AccountNo <accountNo> and <ref1> and <ref2>
    And the user click on continue
    And the user validates the transfer details on the Review Page
    And the user clicks Approve and verify the Transaction
    And the user landing the transaction status screen
    And the user validates the transfer details on the confirmation Screen
    And the user click on done button

    Examples:
      | amount | accountNo  | ref1 | ref2 |
      | 0.01   | 1400001622 | Sit1 |Sit2  |

  Scenario Outline: Verify the bank transfer flow to KDB Account is unable to proceed when enter invalid account.
    Given the user enters the PIN and landing to the Dashboard
    And  the user checks the Available Balance
    When the user initiates a Bank Transfer for <amount>
    And verify the input details in bank transfer screen
    And the user selects KAF DB Account from the account dropdown
    And the user enter the invalidAccountNo <InvalidAccountNo> and verify the error msg and enter the all details <accountNo> and <ref1> and <ref2>
#    And the user enter the All Details in Bank Transfer Screen and enter the AccountNo <accountNo> and <ref1> and <ref2>
    And the user click on continue
    And the user validates the transfer details on the Review Page
    And the user clicks Approve and verify the Transaction
    And the user landing the transaction status screen
    And the user validates the transfer details on the confirmation Screen
    And the user click on done button
    And the user check the transaction history
    And the user validates the transfer details on the confirmation Screen

    @MP19-T738
    Examples:
      | amount | accountNo  | ref1 | ref2 |InvalidAccountNo|
      | 0.01   | 1400001622 | Sit1 |Sit2  |1400001623      |


  Scenario Outline: Verify the bank transfer flow to KDB Account is unable to proceed when Reference 1 is empty.
    Given the user enters the PIN and landing to the Dashboard
    And  the user checks the Available Balance
    When the user initiates a Bank Transfer for <amount>
    And verify the input details in bank transfer screen
    And the user selects KAF DB Account from the account dropdown
    And user enter the All Details in Bank Transfer Screen and enter the AccountNo <accountNo>
    And the user able to proceed when Reference 1 is empty and Unable to proceed to the SecureKAF screen
    Examples:
      | amount | accountNo  |
      | 0.01   | 1400001622 |

  Scenario Outline: Verify the bank transfer flow to KDB Account is fail when click Reject button on SecureKAF Screen
    Given the user enters the PIN and landing to the Dashboard
    And  the user checks the Available Balance
    When the user initiates a Bank Transfer for <amount>
    And verify the input details in bank transfer screen
    And the user selects KAF DB Account from the account dropdown
    And the user enter the All Details in Bank Transfer Screen and enter the AccountNo <accountNo> and <ref1> and <ref2>
    And the user click on continue
    And the user validates the transfer details on the Review Page
    And the user clicks Reject and verify the UnsuccessFul Transaction
    And the user validates the transfer details on the unconfirmation Screen
    And the user click on done button
    And the user check the transaction history

    @MP19-T736
    Examples:
      | amount | accountNo  | ref1 | ref2 |
      | 0.02   | 1400001622 | Sit1 |Sit2  |

