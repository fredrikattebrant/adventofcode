package se.attebrant.aoc2025;

import java.io.IOException;
import java.util.List;
import se.attebrant.common.AbstractAdvent;

public class Advent08 extends AbstractAdvent {

  public Advent08(boolean isTest) {
    super("2025", isTest);
  }

  public static void main(String[] args) throws IOException {
    var isTest = true;
    Advent08 advent = new Advent08(isTest);
    advent.debug = true;
    String day = getDayPart(advent);
    print("Result day " + day + ", part1: " + advent.solve1(day, false, isTest));
    // print("Result day " + day + ", part2: " + advent.solve2(day, true, isTest));
  }

  private long solve1(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> input = readData(day, false, isTest);
    List<Position> positions = input.stream().map((line) -> convertToPos(line)).toList();

    Position firstPos = positions.get(0);
    double minDistance = Double.MAX_VALUE;
    Position closestPosition = null;
    for (int i = 1; i < positions.size(); i++) {
      var pos = positions.get(i);
      var distance = euclidanDistance(firstPos, pos);
      log(pos + ": " + distance);
      if (distance < minDistance) {
        minDistance = distance;
        closestPosition = pos;
      }
    }

    log(closestPosition + " -> " + minDistance);


    long result = 0;
    log("");
    return result;
  }

  private Position convertToPos(String line) {
    var split = line.split(",");
    return new Position( //
        Integer.parseInt(split[0]), //
        Integer.parseInt(split[1]), //
        Integer.parseInt(split[2]));
  }

  record Position(int x, int y, int z) {

    @Override
    public final String toString() {
      return x + "," + y + "," + z;
    }
  };

  private double euclidanDistance(Position a, Position b) {
    var xDelta = (a.x - b.x);
    var yDelta = (a.y - b.y);
    var zDelta = (a.z - b.z);
    var distance = Math.sqrt(xDelta * xDelta + yDelta * yDelta + zDelta * zDelta);
    return distance;

  }

}
