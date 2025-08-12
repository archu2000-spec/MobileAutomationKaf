package org.kaf.StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.testng.Assert;
import org.kaf.Hooks.AppiumHooks;
import org.kaf.Pages.IntraBankPaymentPage;
import org.kaf.utilities.CustomSoftAssert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;


public class IntraBankPaymentSteps {

    private static final Logger logger = LoggerFactory.getLogger(IntraBankPaymentSteps.class);

    CustomSoftAssert customSoftAssert = new CustomSoftAssert();

    Map<String, String> IntraBankPaymentPageMap = new HashMap<>();

    private final IntraBankPaymentPage intraBankPaymentPage;

//     scrollActions = new ScrollActions(androidDriver);

    public IntraBankPaymentSteps() {
        this.intraBankPaymentPage = new IntraBankPaymentPage(AppiumHooks.getDriver());
        logger.info("IntraBankPaymentSteps initialized with driver from AppiumHooks.");
    }


    @Given("the user enters the PIN and landing to the Dashboard")
    public void theUserEntersThePinAndLandingToTheDashboard() {
        try {
            intraBankPaymentPage.clickCancel();
            logger.info("Clicked Cancel Notifications Successfully.");
            intraBankPaymentPage.clickCancelOnBiometric();
            logger.info("Clicked Cancel Successfully in biometric screen");
//            if(intraBankPaymentPage.gettingError()){
//                logger.info("Error displayed 'Oops! Something went wrong. Please try again later or contact support if needed.");
//            }else{
//                logger.warn("Successfully launched Welcome Back Screen");
//            }
            if (intraBankPaymentPage.isWelcomeBackTextDisplayed()) {
                logger.info("Successfully displayed 'Welcome Back' text.");
            } else {
                logger.warn("Warning: 'Welcome Back' text was not displayed.");
            }
            intraBankPaymentPage.enterPin();
            logger.info("entered 6 digit pin Successfully");
            if (intraBankPaymentPage.isAvailableBalanceDashBoardDisplayed()) {
                logger.info("Successfully displayed 'AvailableBalanceDashBoard'.");
            } else {
                logger.warn("Warning: 'AvailableBalanceDashBoard' was not displayed.");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @Given("the user enter the incorrect PIN and landing to the Dashboard")
    public void theUserEnterTheIncorrectPinAndLandingToTheDashboard() {
        try {
            intraBankPaymentPage.clickCancel();
            logger.info("Clicked Cancel Notifications Successfully.");
            intraBankPaymentPage.clickCancelOnBiometric();
            logger.info("Clicked Cancel Successfully in biometric screen");
            if (intraBankPaymentPage.isWelcomeBackTextDisplayed()) {
                logger.info("Successfully displayed 'Welcome Back' text.");
            } else {
                logger.warn("Warning: 'Welcome Back' text was not displayed.");
            }
            intraBankPaymentPage.enterIncorrectPin();
            logger.info("entered incorrect pin Successfully");
            if (intraBankPaymentPage.isInvalidPinIncorrectlyDisplayed()) {
                logger.info("Successfully displayed 'You have entered your 6 digit pin incorrectly.");
            } else {
                logger.warn("Warning: 'You have entered your 6 digit pin incorrectly.' was not displayed.");
            }
            intraBankPaymentPage.enterPin();
            logger.info("entered 6 digit pin Successfully");
            if (intraBankPaymentPage.isAvailableBalanceDashBoardDisplayed()) {
                logger.info("Successfully displayed 'AvailableBalanceDashBoard'.");
            } else {
                logger.warn("Warning: 'AvailableBalanceDashBoard' was not displayed.");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user checks the Available Balance")
    public void theUserChecksTheAvailableBalance() {
        try {
            intraBankPaymentPage.clickEyeIcon();
            logger.info("Successfully clicked Eye Icon");
            IntraBankPaymentPageMap.put("AvailableBalance", intraBankPaymentPage.getAvailableBalance());
            intraBankPaymentPage.clickTransferIcon();
            logger.info("Successfully clicked Transfer Icon");
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("^the user enter the incorrect PIN and landing to the Transfers Screen and enter the (.+)")
    public void theUserEnterTheIncorrectPinAndLndingToTheTransfersScreenAndEnterTheAmount(String Amount) {
        try {
            intraBankPaymentPage.clickEyeIcon();
            logger.info("Successfully clicked Eye Icon");
            IntraBankPaymentPageMap.put("AvailableBalance", intraBankPaymentPage.getAvailableBalance());
            intraBankPaymentPage.clickTransferIcon();
            logger.info("Successfully clicked Transfer Icon");
            intraBankPaymentPage.enterIncorrectPin();
            logger.info("entered incorrect pin Successfully");
            if (intraBankPaymentPage.isInvalidPinIncorrectlyDisplayed()) {
                logger.info("Successfully displayed 'You have entered your 6 digit pin incorrectly.");
            } else {
                logger.warn("Warning: 'You have entered your 6 digit pin incorrectly.' was not displayed.");
            }
            intraBankPaymentPage.enter6DigitPin();
            logger.info("entered 6 digit pin Successfully");
            if (intraBankPaymentPage.isTransfersScreenDisplayed()) {
                logger.info("Successfully displayed 'TransfersScreen'.");
            } else {
                logger.warn("Warning: 'TransfersScreen' was not displayed.");
            }
            intraBankPaymentPage.clickBankTransfer();
            logger.info("Successfully clicked Bank Transfer");
            if (intraBankPaymentPage.isBankTransferScreenDisplayed()) {
                logger.info("Successfully displayed 'BankTransferScreen'.");
            } else {
                logger.warn("Warning: 'BankTransferScreen' was not displayed.");
            }
            intraBankPaymentPage.enterAmount(Amount);
            logger.info("Successfully entered Amount");
            if (intraBankPaymentPage.isReminderMsgDisplayed()) {
                logger.info("Successfully displayed 'ReminderMsg'.");
            } else {
                logger.warn("Warning: 'ReminderMsg' was not displayed.");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }


    @And("^the user initiates a Bank Transfer for (.+)")
    public void theUserInitiatesABankTransfer(String Amount) {
        try {
            intraBankPaymentPage.enter6DigitPin();
            logger.info("entered 6 digit pin Successfully");
            if (intraBankPaymentPage.isTransfersScreenDisplayed()) {
                logger.info("Successfully displayed 'TransfersScreen'.");
            } else {
                logger.warn("Warning: 'TransfersScreen' was not displayed.");
            }
            intraBankPaymentPage.clickBankTransfer();
            logger.info("Successfully clicked Bank Transfer");
            if (intraBankPaymentPage.isBankTransferScreenDisplayed()) {
                logger.info("Successfully displayed 'BankTransferScreen'.");
            } else {
                logger.warn("Warning: 'BankTransferScreen' was not displayed.");
            }
            intraBankPaymentPage.enterAmount(Amount);
            logger.info("Successfully entered Amount");
            if (intraBankPaymentPage.isReminderMsgDisplayed()) {
                logger.info("Successfully displayed 'ReminderMsg'.");
            } else {
                logger.warn("Warning: 'ReminderMsg' was not displayed.");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user selects KAF DB Account from the account dropdown")
    public void theUserSelectsKAFDBAccountFromTheAccountDropDown() {
        try {
            intraBankPaymentPage.clickContinue();
            if (intraBankPaymentPage.isBankTransferScreenDisplayed()) {
                logger.info("Successfully displayed 'BankTransferScreen'.");
            } else {
                logger.warn("Warning: 'BankTransferScreen' was not displayed.");
            }
            intraBankPaymentPage.clickRecipientAccountDropDown();
            logger.info("Successfully clicked Recipient Account Dropdown.");
            intraBankPaymentPage.selectKAFDBAccount();
            logger.info("Successfully clicked KAF Digital Bank");
            IntraBankPaymentPageMap.put("RecipientAccount", intraBankPaymentPage.getKAFDBAccount());
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("^the user enter the invalidAccountNo (.+) and verify the error msg and enter the all details (.+) and (.+) and (.+)")
    public void theUserEnterTheInvalidAccountNoAndVerifyTheErrorMsgAndEnterTheAllDetails(String invalidAccountNo,String AccountNo,String ref1,String ref2) {
        try {
            intraBankPaymentPage.clickTransferType();
            logger.info("Successfully clicked Transfer Type.");
            intraBankPaymentPage.selectFundTransfer();
            logger.info("Successfully select Fund Transfer.");
            IntraBankPaymentPageMap.put("TransferType", intraBankPaymentPage.getTransferType());
            intraBankPaymentPage.enterInvalidAccountNo(invalidAccountNo);
            if (intraBankPaymentPage.isInvalidAccountNumberTextDisplayed()) {
                logger.info("Successfully displayed 'invalidAccountNumberText");
            } else {
                logger.warn("Warning: 'invalidAccountNumberText' was not displayed.");
            }
            intraBankPaymentPage.clearAccountNo();
            logger.info("Account number field cleared successfully.");
            intraBankPaymentPage.enterAccountNo(AccountNo);
            IntraBankPaymentPageMap.put("AccountNo", intraBankPaymentPage.getAccountNo());
            intraBankPaymentPage.enterReference1(ref1);
            IntraBankPaymentPageMap.put("Reference1", intraBankPaymentPage.getReference1());
//            scrollActions.scrollDown();
            intraBankPaymentPage.enterReference2(ref2);
            IntraBankPaymentPageMap.put("Reference2", intraBankPaymentPage.getReference2());
        } catch (Exception e) {
        logger.error(e.getMessage());
        e.printStackTrace();
        Assert.fail(e.getMessage());
    }
}


    @And("^the user enter the All Details in Bank Transfer Screen and enter the AccountNo (.+) and (.+) and (.+)")
    public void theUserEnterTheAllDetailsInBankTransferScreenAndentertheAccountNoandRef1andRef2(String AccountNo, String ref1, String ref2) {
        try {
            intraBankPaymentPage.clickTransferType();
            logger.info("Successfully clicked Transfer Type.");
            intraBankPaymentPage.selectFundTransfer();
            logger.info("Successfully select Fund Transfer.");
            IntraBankPaymentPageMap.put("TransferType", intraBankPaymentPage.getTransferType());
            intraBankPaymentPage.enterAccountNo(AccountNo);
            IntraBankPaymentPageMap.put("AccountNo", intraBankPaymentPage.getAccountNo());
            intraBankPaymentPage.enterReference1(ref1);
            IntraBankPaymentPageMap.put("Reference1", intraBankPaymentPage.getReference1());
            intraBankPaymentPage.enterReference2(ref2);
            IntraBankPaymentPageMap.put("Reference2", intraBankPaymentPage.getReference2());
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("^user enter the All Details in Bank Transfer Screen and enter the AccountNo (.+)")
    public void UserEnterTheAllDetailsInBankTransferScreenAndentertheAccountNo(String AccountNo) {
        try {
            intraBankPaymentPage.clickTransferType();
            logger.info("Successfully clicked Transfer Type.");
            intraBankPaymentPage.selectFundTransfer();
            logger.info("Successfully select Fund Transfer.");
            IntraBankPaymentPageMap.put("TransferType", intraBankPaymentPage.getTransferType());
            intraBankPaymentPage.enterAccountNo(AccountNo);
            IntraBankPaymentPageMap.put("AccountNo", intraBankPaymentPage.getAccountNo());
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }


    @And("the user able to proceed when Reference 1 is empty and Unable to proceed to the SecureKAF screen")
    public void theUserAbleToProceedWhenReference1IsEmptyAndUnableToProceedToTheSecureKAFScreen() {
        try {
            intraBankPaymentPage.clickContinue();
            logger.info("Successfully clicked Continue.");
            if (intraBankPaymentPage.isContinueButtonDisabled()) {
                logger.info("Successfully Disabled 'Continue button'.");
            } else {
                logger.warn("Warning: 'Continue button' was not disabled");
            }}catch(Exception e){
                logger.error(e.getMessage());
                e.printStackTrace();
                Assert.fail(e.getMessage());
            }
        }



    @And("the user validates the transfer details on the Review Page")
    public void theUserValidatesTheTransferDetailsOnTheReviewPage() {
        try {
            customSoftAssert.assertElementTextContains("TransferFrom", IntraBankPaymentPageMap.get("TransferFrom").replace("(1400001541)", ""), intraBankPaymentPage.validateFrom());
            customSoftAssert.assertElementTextContains("AmountToTransfer", IntraBankPaymentPageMap.get("AmountToTransfer"), intraBankPaymentPage.validateAmount().replace("MYR ", ""));
            customSoftAssert.assertElementTextContains("RecipientAccount", IntraBankPaymentPageMap.get("RecipientAccount").replace(" DB Account", ""), intraBankPaymentPage.validateKafBank().replace(" Digital Bank", ""));
            customSoftAssert.assertElementTextContains("AccountNo", IntraBankPaymentPageMap.get("AccountNo"), intraBankPaymentPage.validateAccountNo());
            customSoftAssert.assertElementTextContains("TransferType", IntraBankPaymentPageMap.get("TransferType"), intraBankPaymentPage.validateTransferType());
            customSoftAssert.assertElementTextContains("Reference1", IntraBankPaymentPageMap.get("Reference1"), intraBankPaymentPage.validateReference1());
            customSoftAssert.assertElementTextContains("Reference2", IntraBankPaymentPageMap.get("Reference2"), intraBankPaymentPage.validateReference2());
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user clicks Approve and verify the Transaction")
    public void theUserClicksApprove() {
        try {
            intraBankPaymentPage.clickApprove();
            logger.info("Successfully clicked Approve.");
            if (intraBankPaymentPage.isTransactionProcessDisplayed()) {
                logger.info("Successfully displayed 'Transaction Process' screen.");
            } else {
                logger.warn("Warning: 'Transaction Process' screen was not displayed.");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user clicks Reject and verify the UnsuccessFul Transaction")
    public void theUserClicksRejectAndVerifyTheUnscuccessfulTransaction() {
        try {
            intraBankPaymentPage.clickReject();
            logger.info("Successfully clicked Reject.");
            if (intraBankPaymentPage.isUnsuccessfulStatusDisplayed()) {
                logger.info("Successfully displayed 'UnsuccessFul' Status.");
            } else {
                logger.warn("Warning: 'UnsuccessFul' Status was not displayed.");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("verify the input details in bank transfer screen")
    public void verifyTheInputDetailsInBankTransferScreen() {
        try {
            IntraBankPaymentPageMap.put("TransferFrom", intraBankPaymentPage.getTransferFrom());
            IntraBankPaymentPageMap.put("AmountToTransfer", intraBankPaymentPage.getAmountToTransfer());
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user landing the transaction status screen")
    public void theUserLandingTheTransactionStatusScreen() {

        try {
            if (intraBankPaymentPage.isTransactionPlacedDisplayed() ||
                    intraBankPaymentPage.isTransferModePopUpDisplayed()||
                    intraBankPaymentPage.isSucessDisplayed()) {
                logger.info("One of the expected success screens was displayed.");
            } else {
                logger.error("'Status Screen' was not displayed.");
            }
        } catch (Exception e) {
            logger.error("An error occurred during status screen check: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to an exception during status screen check: " + e.getMessage());
        }
//        try {
//            if (intraBankPaymentPage.isTransactionPlacedDisplayed()) {
//                logger.info("Successfully displayed 'Transfer Mode Pop Up'.");
//            }
//            else if (intraBankPaymentPage.isTransferModePopUpDisplayed()) {
//                logger.info("Successfully displayed 'Success' screen.");
//            }
//            else if (intraBankPaymentPage.isSucessDisplayed()) {
//                logger.info("Successfully displayed 'Trasaction Placed'.");
//            } else {
//                logger.error("'Status Screen' was not displayed.");
//            }
//        } catch (Exception e) {
//            logger.error(e.getMessage());
//            e.printStackTrace();
//            Assert.fail(e.getMessage());
//        }
    }


    @And("the user validates the transfer details on the confirmation Screen")
    public void theUserValidatesTheTransferDetailsOnTheConfirmationScreen() {
        try {
            customSoftAssert.assertElementTextContains("TransferFrom", IntraBankPaymentPageMap.get("TransferFrom").replace("(1400001541)", ""), intraBankPaymentPage.validateFrom());
            customSoftAssert.assertElementTextContains("AmountToTransfer", IntraBankPaymentPageMap.get("AmountToTransfer"), intraBankPaymentPage.validateAmount());
            customSoftAssert.assertElementTextContains("RecipientAccount", IntraBankPaymentPageMap.get("RecipientAccount").replace(" DB Account", ""), intraBankPaymentPage.validateKafBank().replace(" Digital Bank", ""));
            customSoftAssert.assertElementTextContains("AccountNo", IntraBankPaymentPageMap.get("AccountNo"), intraBankPaymentPage.validateAccountNo());
            customSoftAssert.assertElementTextContains("TransferType", IntraBankPaymentPageMap.get("TransferType"), intraBankPaymentPage.validateTransferType());
            customSoftAssert.assertElementTextContains("Reference1", IntraBankPaymentPageMap.get("Reference1"), intraBankPaymentPage.validateReference1());
            customSoftAssert.assertElementTextContains("Reference2", IntraBankPaymentPageMap.get("Reference2"), intraBankPaymentPage.validateReference2());
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user validates the transfer details on the unconfirmation Screen")
    public void theUserValidatesTheTransferDetailsOnTheUnonfirmationScreen() {
        try {
            customSoftAssert.assertElementTextContains("TransferFrom", IntraBankPaymentPageMap.get("TransferFrom"), intraBankPaymentPage.validateFrom());
            customSoftAssert.assertElementTextContains("AmountToTransfer", IntraBankPaymentPageMap.get("AmountToTransfer"), intraBankPaymentPage.validateAmount());
            customSoftAssert.assertElementTextContains("RecipientAccount", IntraBankPaymentPageMap.get("RecipientAccount").replace(" DB Account", ""), intraBankPaymentPage.validateKafBank().replace(" Digital Bank", ""));
            customSoftAssert.assertElementTextContains("AccountNo", IntraBankPaymentPageMap.get("AccountNo"), intraBankPaymentPage.validateAccountNo());
            customSoftAssert.assertElementTextContains("TransferType", IntraBankPaymentPageMap.get("TransferType"), intraBankPaymentPage.validateTransferType());
            customSoftAssert.assertElementTextContains("Reference1", IntraBankPaymentPageMap.get("Reference1"), intraBankPaymentPage.validateReference1());
            customSoftAssert.assertElementTextContains("Reference2", IntraBankPaymentPageMap.get("Reference2"), intraBankPaymentPage.validateReference2());
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user click on done button")
    public void theUserClickOnDoneButton() {
        try {
            intraBankPaymentPage.clickDone();
            logger.info("Successfully clicked Done.");
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user check the transaction history")
    public void theUserCheckTheTransactionHistory() {
        try {
            intraBankPaymentPage.clickAccounts();
            logger.info("Successfully clicked Accounts icon.");
            intraBankPaymentPage.clickBasicPlus();
            logger.info("Successfully clicked Basic Plus.");
            intraBankPaymentPage.clickRecentTransaction();
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    @And("the user click on continue")
    public void theUserClickOnContinue() {
        intraBankPaymentPage.clickContinue();
        logger.info("Successfully clicked Continue.");
        if (intraBankPaymentPage.isSecureKafScreenDisplayed()) {
            logger.info("Successfully displayed 'SecureKafScreen'.");
        } else {
            logger.warn("Warning: 'SecureKafScreen' was not displayed.");
        }
        if (intraBankPaymentPage.isReviewTranscationDetailScreenDisplayed()) {
            logger.info("Successfully displayed 'ReviewTranscationDetailScreen'.");
        } else {
            logger.warn("Warning: 'ReviewTranscationDetailScreen' was not displayed.");
        }
    }
}
