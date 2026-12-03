package se.attebrant.aoc2025;

import java.util.ArrayList;
import java.util.List;

public class Range implements Comparable<Range> {

  private long start;
  private long end;

  Range(long start, long end) {
    this.start = start;
    this.end = end;
  }

  Range(String range) {
    String[] split = range.split("-");
    this.start = Long.parseLong(split[0]);
    this.end = Long.parseLong(split[1]);
  }

  public long getStart() {
    return start;
  }

  public void setStart(long start) {
    this.start = start;
  }

  public long getEnd() {
    return end;
  }

  public void setEnd(long end) {
    this.end = end;
  }

  boolean isInRange(long value) {
    return value >= start && value <= end;
  }

  List<Long> getFreshIDs() {
    List<Long> freshIDs = new ArrayList<>();
    for (long id = start; id <= end; id++) {
      freshIDs.add(id);
    }
    System.out.println("Range: " + start + "-" + end + " => " + freshIDs);
    return freshIDs;
  }

  @Override
  public String toString() {
    return "Range: " + start + "-" + end;
  }

  @Override
  public int compareTo(Range o) {
    if (this.start < o.start) {
      return -1;
    }
    if (this.start > o.start) {
      return 1;
    }
    return 0;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Range)) {
      return false;
    }
    Range objRange = (Range) obj;
    return this.start == objRange.start && this.end == objRange.end;

  }
}
