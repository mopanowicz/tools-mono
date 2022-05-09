package eu.opanowicz.utils;

import java.awt.AWTException;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Robot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class Insomnia {

  static final Logger log = LoggerFactory.getLogger(Insomnia.class);

  public static void main(String... args) throws AWTException {
    long millis = args.length == 1 ? Long.parseLong(args[0]) : 60000;
    log.info("insomnia {}ms", millis);
    boolean end = false; // for SonarLint :O)
    while (!end) {
      PointerInfo pointerInfo = MouseInfo.getPointerInfo();
      Robot robot = new Robot(pointerInfo.getDevice());
      Point location = pointerInfo.getLocation();
      robot.mouseMove(location.x, location.y);
      log.info("location {}", location);
      try {
        Thread.sleep(millis);
      } catch (InterruptedException e) {
        end = true;
        Thread.currentThread().interrupt();
      }
    }
  }
}
