package se.attebrant.aoc2025;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import se.attebrant.common.AbstractAdvent;

public class Advent11 extends AbstractAdvent {

  public Advent11(boolean isTest) {
    super("2025", isTest);
  }

  public static void main(String[] args) throws IOException {
    var isTest = false;
    Advent11 advent = new Advent11(isTest);
    advent.debug = false;
    String day = getDayPart(advent);
    print("Result day " + day + ", part1: " + advent.solve1(day, false, isTest));
    print("Result day " + day + ", part2: " + advent.solve2(day, true, isTest));
  }

  private long solve1(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> input = readData(day, false, isTest);

    Map<String, List<String>> device2outputs = new HashMap<>();

    for (String line : input) {
      String[] split = line.split(":");
      String device = split[0];
      String[] outputsSplit = split[1].trim().split(" ");
      List<String> outputs = Arrays.stream(outputsSplit).map((output) -> output.trim()).toList();
      device2outputs.put(device, outputs);
    }

    // Start with "you":
    List<String> outputs = device2outputs.get("you");
    List<String> paths = new ArrayList<>();
    for (String output : outputs) {
      process1(output, device2outputs, paths, "you>", 0);
    }


    long result = paths.size();
    log("");
    return result;
  }

  private String process1(String output, Map<String, List<String>> device2outputs,
      List<String> paths, String path, long count) {
    if (paths.size() % 10000 == 0) {
      System.out.print(".");
    }
    log(path);
    path += output + ">";
    if (output.equals("out")) {
      log(path);
      paths.add(path);
      return path;
    }
    List<String> outputs = device2outputs.get(output);
    for (String next : outputs) {
      process2(next, device2outputs, paths, path, count + 1);
    }
    return path;
  }

  private long solve2(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> input = readData(day, isPart2, isTest);

    Map<String, List<String>> device2outputs = new HashMap<>();

    for (String line : input) {
      String[] split = line.split(":");
      String device = split[0];
      String[] outputsSplit = split[1].trim().split(" ");
      List<String> outputs = Arrays.stream(outputsSplit).map((output) -> output.trim()).toList();
      device2outputs.put(device, outputs);
    }

    // Start with "svr":
    List<String> outputs = device2outputs.get("svr");
    List<String> paths = new ArrayList<>();
    for (String output : outputs) {
      process2(output, device2outputs, paths, "svr>", 0);
    }

    // Check that the paths contains both "dac" and "fft":
    long validPathCount =
        paths.stream().filter((p1) -> p1.contains("dac")).filter((p2) -> p2.contains("fft")).count();


    log("");
    return validPathCount;
  }

  // TODO Rewrite to speed up and reduce memory thirst...
  private String process2(String output, Map<String, List<String>> device2outputs,
      List<String> paths, String path, long count) {
    if (paths.size() % 10000 == 0) {
      System.out.print(".");
    }
    log(path);
    path += output + ">";
    if (output.equals("out")) {
      log(path);
      paths.add(path);
      return path;
    }
    List<String> outputs = device2outputs.get(output);
    for (String next : outputs) {
      process2(next, device2outputs, paths, path, count + 1);
    }
    return path;
  }

}
