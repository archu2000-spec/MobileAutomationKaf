package org.kaf.Pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.kaf.utilities.TestUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;


public class IntraBankPaymentPage extends BasePage {

    /**
     * Constructor to initialize the driver and PageFactory elements.
     *
     * @param driver AppiumDriver instance.
     */
    public IntraBankPaymentPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"android:id/button2\")")
    private WebElement clickCancel;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"1\"]")
    public WebElement enter1Pin;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"1\"]")
    public WebElement enter2Pin;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"0\"]")
    public WebElement enter3Pin;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"1\"]")
    public WebElement enter4Pin;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"2\"]")
    public WebElement enter5Pin;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"0\"]")
    public WebElement enter6Pin;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.android.systemui:id/button_negative\"]")
    private WebElement clickCancelOnBiometric;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Available Balance\")")
    private WebElement getAvailableBalanceText;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(0)")
    private WebElement clickEyeIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"$12,783.54\"]")
    private WebElement getAvailableAmount;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.ViewGroup\").instance(39)")
    private WebElement clickTransferIcon;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Bank Transfer\")")
    private WebElement clickBankTransfer;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"50.00\")")
    private WebElement enterAmount;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Continue\")")
    private WebElement clickContinue;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"0.01\")")
    private WebElement getAmountToTransfer;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(2)")
    private WebElement clickRecipientAccountDropDown;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Continue\")")
    private WebElement selectKAFDBAccount;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(4)")
    private WebElement clickTransferType;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.LinearLayout\").instance(3)")
    private WebElement selectFundTransfer;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Eg. 161181097440\")")
    private WebElement enterAccountNo;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Enter a reference\").instance(0)")
    private WebElement enterReference1;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"Enter a reference\"]")
    private WebElement enterReference2;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Approve\")")
    private WebElement clickApprove;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Done\")")
    private WebElement clickDone;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"MYR 0.01\")")
    private WebElement validateAmount;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"KAF Digital Bank\")")
    private WebElement validateKafBank;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"tesing kaf /\")")
    private WebElement validateFrom;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"1400001622\")")
    private WebElement validateAccountNo;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Fund Transfer\")")
    private WebElement validateTransferType;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sit1\")")
    private WebElement validateReference1;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sit2\")")
    private WebElement validateReference2;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.ViewGroup\").instance(26)")
    private WebElement getTransactionProcess;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Success\")")
    private WebElement getSucessStatus;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"1400001622\")")
    private WebElement getAccountNo;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sit1\")")
    private WebElement getReference1;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sit2\")")
    private WebElement getReference2;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Welcome Back\")")
    private WebElement getWelcomeBackText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"tesing kaf /(1400001541)\"]")
    private WebElement getTransferFrom;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Fund Transfer\")")
    private WebElement getTransferType;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Transfer Made\")")
    private WebElement getTransferMode;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"KAF DB Account\")")
    private WebElement getKAFDBAccount;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Transfers\")")
    private WebElement getTransfersScreen;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Bank Transfer\")")
    private WebElement getBankTransferScreen;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"SecureKAF\")")
    private WebElement getSecureKafScreen;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Review Your Transfer Detail\")")
    private WebElement getReviewDetailScreen;

    public void clickCancel() {
        TestUtils.waitForVisibility(driver, clickCancel, 150).click();
    }

    public void clickCancelOnBiometric() {
        TestUtils.waitForClickability(driver, clickCancelOnBiometric, 50).click();

    }

    public void enterPin() {
        TestUtils.waitForClickability(driver, enter1Pin, 50).click();
        TestUtils.waitForClickability(driver, enter2Pin, 50).click();
        TestUtils.waitForClickability(driver, enter3Pin, 50).click();
        TestUtils.waitForClickability(driver, enter4Pin, 50).click();
        TestUtils.waitForClickability(driver, enter5Pin, 70).click();
        TestUtils.waitForClickability(driver, enter6Pin, 70).click();
    }

    public boolean isAvailableBalanceDashBoardDisplayed() {
        return TestUtils.waitForVisibility(driver, getAvailableBalanceText, 50).isDisplayed();
    }

    public void clickEyeIcon() {
        TestUtils.waitForVisibility(driver, clickEyeIcon, 50).click();
    }

    public String getAvailableBalance() {
        return TestUtils.waitForVisibility(driver, getAvailableAmount, 30).getText();
    }

    public void clickTransferIcon() {
        TestUtils.waitForVisibility(driver, clickTransferIcon, 50).click();
    }

    public void enter6DigitPin() {
        TestUtils.waitForClickability(driver, enter1Pin, 50).click();
        TestUtils.waitForClickability(driver, enter2Pin, 50).click();
        TestUtils.waitForClickability(driver, enter3Pin, 50).click();
        TestUtils.waitForClickability(driver, enter4Pin, 50).click();
        TestUtils.waitForClickability(driver, enter5Pin, 70).click();
        TestUtils.waitForClickability(driver, enter6Pin, 100).click();
    }

    public void clickBankTransfer() {
        TestUtils.waitForVisibility(driver, clickBankTransfer, 100).click();
    }

    public void enterAmount(String amount) {
        TestUtils.waitForVisibility(driver, enterAmount, 50).sendKeys(amount);
    }

    public void clickContinue() {
        TestUtils.waitForVisibility(driver, clickContinue, 50).click();
    }

    public void clickRecipientAccountDropDown() {
        TestUtils.waitForVisibility(driver, clickRecipientAccountDropDown, 50).click();
    }

    public void selectKAFDBAccount() {
        TestUtils.waitForVisibility(driver, selectKAFDBAccount, 50).click();
    }

    public String getKAFDBAccount() {
        return TestUtils.waitForVisibility(driver, getKAFDBAccount, 50).getText();
    }

    public void clickTransferType() {
        TestUtils.waitForVisibility(driver, clickTransferType, 50).click();
    }

    public void selectFundTransfer() {
        TestUtils.waitForVisibility(driver, selectFundTransfer, 50).click();
    }

    public String getTransferType() {
        return TestUtils.waitForVisibility(driver, getTransferType, 50).getText();
    }

    public void enterAccountNo(String accountNo) {
        TestUtils.waitForVisibility(driver, enterAccountNo, 50).sendKeys(accountNo);
    }

    public String getAccountNo() {
        return TestUtils.waitForVisibility(driver, getAccountNo, 50).getText();
    }

    public void enterReference1(String ref1) {
        TestUtils.waitForVisibility(driver, enterReference1, 50).sendKeys(ref1);
    }

    public String getReference1() {
        return TestUtils.waitForVisibility(driver, getReference1, 50).getText();
    }

    public void enterReference2(String ref2) {
        TestUtils.waitForVisibility(driver, enterReference2, 50).sendKeys(ref2);
    }

    public String getReference2() {
        return TestUtils.waitForVisibility(driver, getReference2, 50).getText();
    }

    public void clickApprove() {
        TestUtils.waitForVisibility(driver, clickApprove, 50).click();
    }

    public boolean isTransactionProcessDisplayed() {
        return TestUtils.waitForVisibility(driver, getTransactionProcess, 50).isDisplayed();
    }

    public boolean isSucessDisplayed() {
        return TestUtils.waitForVisibility(driver, getSucessStatus, 30).isDisplayed();
    }

    public boolean isTransferModePopUpDisplayed() {
        return TestUtils.waitForVisibility(driver, getTransferMode, 30).isDisplayed();
    }

    public void clickDone() {
        TestUtils.waitForVisibility(driver, clickDone, 50).click();
    }

    public String validateFrom() {
        return TestUtils.waitForVisibility(driver, validateFrom, 50).getText();
    }

    public String validateAmount() {
        return TestUtils.waitForVisibility(driver, validateAmount, 50).getText();
    }

    public String validateKafBank() {
        return TestUtils.waitForVisibility(driver, validateKafBank, 50).getText();
    }

    public String validateAccountNo() {
        return TestUtils.waitForVisibility(driver, validateAccountNo, 50).getText();
    }

    public String validateTransferType() {
        return TestUtils.waitForVisibility(driver, validateTransferType, 50).getText();
    }

    public String validateReference1() {
        return TestUtils.waitForVisibility(driver, validateReference1, 50).getText();
    }

    public String validateReference2() {
        return TestUtils.waitForVisibility(driver, validateReference2, 50).getText();
    }

    public String getTransferFrom() {
        return TestUtils.waitForVisibility(driver, getTransferFrom, 50).getText();
    }

    public String getAmountToTransfer() {
        return TestUtils.waitForVisibility(driver, getAmountToTransfer, 50).getText();
    }

    public boolean isWelcomeBackTextDisplayed() {
        return TestUtils.waitForVisibility(driver, getWelcomeBackText, 50).isDisplayed();
    }

    public boolean isTransfersScreenDisplayed() {
        return TestUtils.waitForVisibility(driver, getTransfersScreen, 50).isDisplayed();
    }

    public boolean isBankTransferScreenDisplayed() {
        return TestUtils.waitForVisibility(driver, getBankTransferScreen, 50).isDisplayed();
    }

    public boolean isSecureKafScreenDisplayed() {
        return TestUtils.waitForVisibility(driver, getSecureKafScreen, 50).isDisplayed();
    }

    public boolean isReviewTranscationDetailScreenDisplayed() {
        return TestUtils.waitForVisibility(driver, getReviewDetailScreen, 50).isDisplayed();

    }
}



