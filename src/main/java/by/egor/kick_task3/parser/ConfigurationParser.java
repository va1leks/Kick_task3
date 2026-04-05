package by.egor.kick_task3.parser;

import java.util.List;
import static java.lang.Integer.parseInt;

public class ConfigurationParser {

  private int parseCapacity(List<String> lines) {
    return parseInt(lines.get(0).trim());
  }

  private int parseCarCount(List<String> lines) {
    return parseInt(lines.get(1).trim());
  }
}
