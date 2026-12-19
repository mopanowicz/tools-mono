package eu.opanowicz.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractIPs {

  static final String IPV4_REGEX = "\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}";

  public static void main(String[] a) throws IOException {
    Arguments args = new Arguments(a);

    Pattern pattern = Pattern.compile(IPV4_REGEX);

    List<String> blackIps = loadListFile(args.getBlackIps());
    List<String> whiteIps = loadListFile(args.getWhiteIps());
    List<String> whiteUsers = loadListFile(args.getWhiteUsers());

    Set<String> failedIps = new LinkedHashSet<>();
    Map<String, String> skippedIps = new LinkedHashMap<>();

    try (BufferedReader reader = new BufferedReader(new FileReader(args.getFailedLog()))) {
      boolean eof;
      do {
        String line = reader.readLine();

        eof = line == null;

        if (!eof) {
          Matcher m = pattern.matcher(line);
          if (m.find()) {
            String ip = m.group();
            if ((whiteIps.stream().anyMatch(ip::startsWith)
                || whiteUsers.stream().anyMatch(line::contains))
                && !blackIps.contains(ip)) {
              skippedIps.put(ip, line);
            } else {
              failedIps.add(ip);
            }
          }
        }
      } while (!eof);

      failedIps.forEach(System.out::println);
      skippedIps.forEach((ip, logLine) -> System.err.println(ip +" "+ logLine));
    }
  }

  static List<String> loadListFile(String blackListFile) throws IOException {
    List<String> blackList = new ArrayList<>();
    if (blackListFile != null) {
      try (BufferedReader reader = new BufferedReader(new FileReader(blackListFile))) {
        String line;
        do {
          line = reader.readLine();
          if (line != null && !line.isBlank()) {
            blackList.add(line);
          }
        } while (line != null);
      }
    }
    return blackList;
  }
}

class Arguments {

  private String failedLog;
  private String blackIps;
  private String whiteIps;
  private String whiteUsers;

  public Arguments(String[] args) {
    int i = 0;
    while (i < args.length) {
      if (args[i].equals("--failed-log")) {
        i++;
        failedLog = args[i];
      } else if (args[i].equals("--black-ips")) {
        i++;
        blackIps = args[i];
      } else if (args[i].equals("--white-ips")) {
        i++;
        whiteIps = args[i];
      } else if (args[i].equals("--white-users")) {
        i++;
        whiteUsers = args[i];
      }
      i++;
    }
  }

  String getFailedLog() {
    return failedLog;
  }

  String getBlackIps() {
    return blackIps;
  }

  String getWhiteIps() {
    return whiteIps;
  }

  String getWhiteUsers() {
    return whiteUsers;
  }
}
