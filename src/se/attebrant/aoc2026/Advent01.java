package se.attebrant.aoc2026;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import se.attebrant.common.AbstractAdvent;

public class Advent01 extends AbstractAdvent {

  public Advent01(boolean isTest) {
    super("2026", isTest);
  }

  public static void main(String[] args) throws IOException {
    var isTest = false;
    Advent01 advent = new Advent01(isTest);
    advent.debug = true;
    String day = getDayPart(advent);
    print("Result day " + day + ", part1: " + advent.solve(day, false, isTest));
    print("Result day " + day + ", part2: " + advent.solve(day, true, isTest));
  }

  private int solve(String day, boolean isPart2, boolean isTest) throws IOException {
    log("=====");
    log("Part" + (isPart2 ? 2 : 1));
    log("=====");
    List<String> input = readData(day, false, isTest);

    Map<Integer, Integer> idMap = new HashMap<>();
    for (String line : input) {
      Integer num = Integer.parseInt(line);
      if (idMap.containsKey(num)) {
        var current = idMap.get(num);
        idMap.put(num, current + 1);
      } else {
        idMap.put(num, 1);
      }
    }
    Comparator<Integer> comparator =
        isPart2 ? Comparator.naturalOrder() : Comparator.reverseOrder();
    List<Map.Entry<Integer, Integer>> top3 =
        idMap.entrySet().stream().sorted(Map.Entry.comparingByValue(comparator))
            .toList().subList(0, 3);

    int result = top3.get(0).getKey() * top3.get(1).getKey() * top3.get(2).getKey();
    return result;
  }
  


}
