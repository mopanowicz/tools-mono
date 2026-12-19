package eu.opanowicz.tools;

import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Robot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class Insomnia implements QuarkusApplication {

  private final Logger log = LoggerFactory.getLogger(getClass());

  @Override
  public int run(String... args) throws Exception {
    long millis = args.length == 1 ? Long.parseLong(args[0]) : 60000;
    log.info("insomnia {}ms", millis);
    boolean end = false;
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
    return 0;
  }
}
