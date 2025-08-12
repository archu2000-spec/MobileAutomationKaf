package org.kaf.StepDefinitions;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;


    public class ScrollActions {

        private AppiumDriver driver;

        public ScrollActions(AppiumDriver driver) {
            this.driver = driver;
        }

        /**
         * Performs a scroll down gesture on the screen.
         */
        public void scrollDown() {
            Dimension size = driver.manage().window().getSize();

            // Calculate start and end points for the scroll
            int startX = size.width / 2;
            int startY = (int) (size.height * 0.8); // Start from 80% down the screen
            int endY = (int) (size.height * 0.2);   // End at 20% down the screen

            // Define the finger used for the scroll
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence scroll = new Sequence(finger, 1);

            // Define the scroll gesture
            scroll.addAction(finger.createPointerMove(Duration.ofMillis(0),
                    PointerInput.Origin.viewport(), new Point(startX, startY)));
//        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.as)) ;
            scroll.addAction(new Pause(finger, Duration.ofMillis(600))); // Hold for 600ms
            scroll.addAction(finger.createPointerMove(Duration.ofMillis(600),
                    PointerInput.Origin.viewport(), new Point(startX, endY)));
//        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.as)) ;

            // Perform the sequence of actions
            driver.perform(Collections.singletonList(scroll));
            System.out.println("Scrolled down once.");
        }
    }


