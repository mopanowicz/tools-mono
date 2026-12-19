package eu.opanowicz.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ArgumentsTest {

  @Test
  void test() {
    String[] a = {
        "--failed-log", "failed.log",
        "--black-ips", "black-ips.list",
        "--white-ips", "white-ips.list",
        "--white-users", "white-users.list"
    };
    Arguments args = new Arguments(a);
    Assertions.assertEquals("failed.log", args.getFailedLog());
    Assertions.assertEquals("black-ips.list", args.getBlackIps());
    Assertions.assertEquals("white-ips.list", args.getWhiteIps());
    Assertions.assertEquals("white-users.list", args.getWhiteUsers());
  }
}
