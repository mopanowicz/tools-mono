package eu.opanowicz.insomnia;

import io.quarkus.runtime.annotations.QuarkusMain;

import java.awt.*;

@QuarkusMain
public class Main {

    public static void main(String... args) throws AWTException {
        long millis = args.length == 1 ? Long.parseLong(args[0]) : 60000;
        System.out.println("insomnia "+ millis);
        boolean end = false; // for SonarLint :O)
        while (!end) {
            PointerInfo pointerInfo = MouseInfo.getPointerInfo();
            Robot robot = new Robot(pointerInfo.getDevice());
            Point location = pointerInfo.getLocation();
            robot.mouseMove(location.x, location.y);
            System.out.println("location "+ location);
            try {
              Thread.sleep(millis);
            } catch (InterruptedException e) {
              end = true;
              Thread.currentThread().interrupt();
            }
        }
    }
}
