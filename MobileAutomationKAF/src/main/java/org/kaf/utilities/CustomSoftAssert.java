package org.kaf.utilities;

// Ensure this import is present if SoftAssert is from TestNG

//import static junit.framework.TestCase.assertEquals;

public class CustomSoftAssert {

    private StringBuilder failureMessages = new StringBuilder();
    private boolean hasFailures = false;

    // This method would be the equivalent of what SoftAssert does internally
    public void assertTrue(boolean condition, String message) {
        if (!condition) {
            System.err.println(message); // Log the failure immediately
            failureMessages.append(message).append("\n");
            hasFailures = true;
            // For a "hard" assert, you would throw new AssertionError(message); here
            // For a "soft" assert (like this example), you just record it.
        }
    }

    public void assertAll() {
        if (hasFailures) {
            throw new AssertionError("The following assertions failed:\n" + failureMessages.toString());
        }
    }

    // You would then build your custom methods using this internal assertTrue
    public void assertElementTextContains(String elementName, String expected, String actual) {
        assertTrue(actual.contains(expected),
                "FAILED: " + elementName + " - Expected to contain: [" + expected + "] but got [" + actual + "]");
    }


    }
