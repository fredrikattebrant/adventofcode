package se.attebrant.aoc2025;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import se.attebrant.common.AbstractAdvent;

public class Advent05 extends AbstractAdvent {

  public Advent05(boolean isTest) {
    super("2025", isTest);
  }

  public static void main(String[] args) throws IOException {
    var isTest = false;
    Advent05 advent = new Advent05(isTest);
    advent.debug = true;
    String day = getDayPart(advent);
    // print("Result day " + day + ", part1: " + advent.solve1(day, false, isTest));
    print("Result day " + day + ", part2: " + advent.solve2(day, true, isTest));
  }

  private long solve2(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> database = readData(day, false, isTest);
    List<String> rangeStrings = new ArrayList<>();
    List<Range> ranges = new ArrayList<>();

    for (String entry : database) {
      if (!entry.isEmpty()) {
        // Get the fresh ranges (read until blank line)
        rangeStrings.add(entry);
        Range range = new Range(entry);
        ranges.add(range);
      } else {
        break;
      }
    }

    Collections.sort(rangeStrings);
    Collections.sort(ranges);

    // long t1 = 0L;
    // for (Range range : ranges) {
    // long count = range.getEnd() - range.getStart() + 1;
    // System.out.println(range + " => " + count);
    // t1 += count;
    // }
    // log("T1: " + t1);

    long total = 0;

    long currentEnd = 0;
    for (Range range : ranges) {
      long start = range.getStart();
      long end = range.getEnd();
      if (start < currentEnd) {
        start = currentEnd + 1;
      }
      if (end < currentEnd) {
        // No new value, end too small, skip
        continue;
        // end = currentEnd + 1;
      }
      long count = end - start + 1;
      total += count;
      currentEnd = end;
    }

    return total;
  }

  private long solve2a(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> database = readData(day, false, isTest);
    List<String> rangeStrings = new ArrayList<>();

    List<Range> ranges = new ArrayList<>();

    for (String entry : database) {
      if (!entry.isEmpty()) {
        // Get the fresh ranges (read until blank line)
        Range range = new Range(entry);
        ranges.add(range);
        rangeStrings.add(entry);
      } else {
        break;
      }
    }

    Collections.sort(rangeStrings);

    List<Long> starts = new ArrayList<>();
    List<Long> ends = new ArrayList<>();

    for (Range range : ranges) {
      Long start = range.getStart();
      Long end = range.getEnd();
      starts.add(start);
      ends.add(end);
    }

    Collections.sort(starts);
    Collections.sort(ends);

    long numberOfFreshIngredients = 0;

    int endIx = 0;
    long currentStart = 0;
    starts.get(0);
    long currentEnd = 0;
    ends.get(0);

    for (int i = 0; i < starts.size(); i++) {
      long start = starts.get(i);
      if (start < currentStart) {
        start = currentStart;
      }
      if (start < currentEnd) {
        start = currentEnd + 1;
      }
      long end = ends.get(endIx++);
      if (end > currentEnd) {
        currentEnd = end;
      }
      long count = end - start + 1;
      // printRange(start, end);
      numberOfFreshIngredients += count;
      log("");
    }



    log("");
    return numberOfFreshIngredients;
  }

  private void printRange(long start, long end) {
    for (long ix = start; ix <= end; ix++) {
      System.out.print(ix + ",");
    }
    System.out.println();
  }

  private long solve1(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> database = readData(day, false, isTest);

    List<Range> ranges = new ArrayList<>();

    long numberOfFreshIDs = 0;
    boolean parseRanges = true;
    for (String entry : database) {
      if (parseRanges) {
        if (!entry.isEmpty()) {
          // Get the fresh ranges (read until blank line)
          Range range = new Range(entry);
          ranges.add(range);
        } else {
          parseRanges = false;
        }
      } else {
        // Check if ingredient is in any of the ranges -> fresh
        Long ingredient = Long.parseLong(entry);
        for (Range range : ranges) {
          if (range.isInRange(ingredient)) {
            numberOfFreshIDs++;
            break;
          }
        }
      }
    }



    log("");
    return numberOfFreshIDs;
  }

}
