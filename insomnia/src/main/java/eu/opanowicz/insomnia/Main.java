package eu.opanowicz.insomnia;

import io.quarkus.runtime.annotations.QuarkusMain;

import java.awt.*;

@QuarkusMain
public class Main {

    public static void main(String... args) throws Exception {
        long millis = args.length == 1 ? Long.parseLong(args[0]) : 60000;
        System.out.println("insomnia "+ millis);
        while (true) {
            PointerInfo pointerInfo = MouseInfo.getPointerInfo();
            Robot robot = new Robot(pointerInfo.getDevice());
            Point location = pointerInfo.getLocation();
            robot.mouseMove(location.x, location.y);
            System.out.println("location "+ location);
            Thread.sleep(millis);
        }
    }
}
