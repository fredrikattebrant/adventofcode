package se.attebrant.aoc2025;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import se.attebrant.common.AbstractAdvent;

public class Advent07 extends AbstractAdvent {

  public Advent07(boolean isTest) {
    super("2025", isTest);
  }

  public static void main(String[] args) throws IOException {
    var isTest = true;
    Advent07 advent = new Advent07(isTest);
    advent.debug = true;
    String day = getDayPart(advent);
    // print("Result day " + day + ", part1: " + advent.solve1(day, false, isTest));
    print("Result day " + day + ", part2: " + advent.solve2(day, true, isTest));
  }

  private long solve1(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> input = readData(day, false, isTest);

    log(input.get(0));
    int splitCount = 0;

    int startPos = input.get(0).indexOf('S');
    Set<Integer> tachyonPositions = new HashSet<>();
    tachyonPositions.add(startPos);
    for (int i = 1; i < input.size(); i++) {
      String line = input.get(i);
      if (!line.contains("^")) {
        // no splitters
        char[] l1 = line.toCharArray();
        for (int tPos : tachyonPositions) {
          l1[tPos] = '|';
        }
        log(new String(l1) + " " + i);
        continue;
      }
      // Check if we hit a splitter
      // Yes -> split into 2
      // Repeat for all tachyons
      Set<Integer> newTPs = new HashSet<>();
      Set<Integer> splitterPos = new HashSet<>();
      for (int pos : tachyonPositions) {
        if (line.charAt(pos) == '^') {
          // split
          newTPs.add(pos - 1);
          newTPs.add(pos + 1);
          splitCount++;
          splitterPos.add(pos);
        } else if (line.charAt(pos) == '.') {
          // keep this tach pos
          newTPs.add(pos);
        }
      }
      tachyonPositions = newTPs;
      String line2print = "";
      String symbol;
      for (int p = 0; p < line.length(); p++) {
        symbol = ".";
        for (int tpos : tachyonPositions) {
          if (p == tpos) {
            symbol = "|";
          }
        }
        for (int spPos : splitterPos) {
          if (p == spPos) {
            symbol = "^";
          }
        }
        line2print += symbol;
      }
      log(line2print + " " + i);

      // Until all hits a splitter
      // or we run out of the diagram (lines)
    }

    log("");
    return splitCount;
  }

  private long solve2(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> input = readData(day, false, isTest);

    log(input.get(0));
    int splitCount = 0;

    int startPos = input.get(0).indexOf('S');
    Set<Integer> tachyonPositions = new HashSet<>();
    tachyonPositions.add(startPos);
    for (int i = 1; i < input.size(); i++) {
      String line = input.get(i);
      if (!line.contains("^")) {
        // no splitters
        char[] l1 = line.toCharArray();
        for (int tPos : tachyonPositions) {
          l1[tPos] = '|';
        }
        log(new String(l1) + " " + i);
        continue;
      }
      // Check if we hit a splitter
      // Yes -> split into 2
      // Repeat for all tachyons
      Set<Integer> newTPs = new HashSet<>();
      Set<Integer> splitterPos = new HashSet<>();
      for (int pos : tachyonPositions) {
        if (line.charAt(pos) == '^') {
          // split
          newTPs.add(pos - 1);
          newTPs.add(pos + 1);
          splitCount++;
          splitterPos.add(pos);
        } else if (line.charAt(pos) == '.') {
          // keep this tach pos
          newTPs.add(pos);
        }
      }
      tachyonPositions = newTPs;
      String line2print = "";
      String symbol;
      for (int p = 0; p < line.length(); p++) {
        symbol = ".";
        for (int tpos : tachyonPositions) {
          if (p == tpos) {
            symbol = "|";
          }
        }
        for (int spPos : splitterPos) {
          if (p == spPos) {
            symbol = "^";
          }
        }
        line2print += symbol;
      }
      log(line2print + " " + i);

      // Until all hits a splitter
      // or we run out of the diagram (lines)
    }

    log("");
    return splitCount;
  }

}
