package eu.opanowicz.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractIPs {
  
  static final String IPV4_REGEX = "\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}";

  public static void main(String[] args) throws IOException {
    String fileName = "local/failed.out";
    Pattern pattern = Pattern.compile(IPV4_REGEX);
    Set<String> ips = new TreeSet<>();
    Set<String> skippedIps = new TreeSet<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
      String line;
      do {
        line = reader.readLine();
        if (line != null) {
          Matcher m = pattern.matcher(line);
          if (m.find()) {
            String ip = m.group();
            if (ip.startsWith("192.168.") || line.contains("michal")) {
              skippedIps.add(ip);
            } else {
              ips.add(ip);
            }
          }
        }
      }
      while (line != null);

      ips.forEach(System.out::println);
      System.out.println("Failed "+ ips.size());
      skippedIps.forEach(System.out::println);
      System.out.println("Skipped "+ skippedIps.size());
    }
  }
}
