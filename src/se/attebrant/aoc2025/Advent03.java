package se.attebrant.aoc2025;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import se.attebrant.common.AbstractAdvent;

public class Advent03 extends AbstractAdvent {

  public Advent03(boolean isTest) {
    super("2025", isTest);
  }

  public static void main(String[] args) throws IOException {
    var isTest = true;
    Advent03 advent = new Advent03(isTest);
    advent.debug = true;
    String day = getDayPart(advent);
    // print("Result day " + day + ", part1: " + advent.solve(day, false, isTest));
    print("Result day " + day + ", part2: " + advent.solve(day, true, isTest));
  }

  private long solve(String day, boolean isPart2, boolean isTest) throws IOException {
    log("Part" + (isPart2 ? 2 : 1));
    log("");
    List<String> banks = readData(day, false, isTest);

    long totalJoltage = 0;
    for (String bank : banks) {
      totalJoltage += isPart2 ? getMaxJoltage2(bank) : getMaxJoltage1(bank);
    }

    return totalJoltage;
  }

  private long getMaxJoltage1(String bank) {
    // Find highest digit in the length - 1 first values
    // Save the position of the highest digit (pos1)
    // Get highest value of the digits starting from (pos1 + 1)
    int len = bank.length();
    int pos1 = 0;
    int high1 = -1;
    for (int i = 0; i < len - 1; i++) {
      int value = Character.getNumericValue(bank.charAt(i));
      if (value > high1) {
        high1 = value;
        pos1 = i;
      }
    }
    int high2 = -1;
    for (int i = pos1 + 1; i < len; i++) {
      int value = Character.getNumericValue(bank.charAt(i));
      if (value > high2) {
        high2 = value;
      }
    }
    int maxJoltage = 10 * high1 + high2;
    log("Bank " + bank + ": max joltage: " + maxJoltage);
    return maxJoltage;
  }

  private long getMaxJoltage2(String bank) {
    // FIXME
    // Need to improve by
    // - from 0..len-1 -> find the largest digit of current vs next
    // - repeat for the remaining digits after the one we found
    // - if we still need more to reach 12, repeat for the digits after
    // - if we still need more to reach 12, repeat for the digits in between
    // TODO implement this... (possibly over complicated approach)


    // Find 12 digits in the bank to get the max joltage
    // Do this by removing the lowest digits first until only 12 remains
    int len = bank.length();
    // Create a list representation of the bank so we can remove digits as we please
    List<Integer> entries = new ArrayList<>();
    for (int i = 0; i < len; i++) {
      entries.add(Character.getNumericValue(bank.charAt(i)));
    }
    List<Integer> indiciesToRemove = new ArrayList<>();
    // Iterate from left to right
    // If the next digit is higher than the current, remove the current
    // To remove - add the current index to the "list of indicies to remove"
    // for (int i = 0; i < len - 1; i++) {
    // int current = entries.get(i);
    // int next = entries.get(i + 1);
    // if (current <= next) {
    // indiciesToRemove.add(i);
    // }
    // if (len - indiciesToRemove.size() == 12) {
    // break;
    // }
    // }

    // Iterate over the bank and save the ones we want to keep for max joltage
    // If the one following is lower, keep the previous
    List<Integer> keep = new ArrayList<>();
    int remaining = 12;
    for (int i = 0; i < len - 1; i++) {
      int current = entries.get(i);
      int next = entries.get(i + 1);
      if (current >= next) {
        keep.add(i);
        remaining -= 1;
        if (remaining == 0) {
          // We have found 12 batteries
          break;
        }
      }
    }

    // Remove the lowest digits we identified by summing up everything else
    long totalJoltage = 0;
    long magnitude = 1;
    for (int i = keep.size() - 1; i >= 0; i--) {
      int keptIx = keep.get(i);
      int keptValue = entries.get(keptIx);
      totalJoltage += magnitude * keptValue;
      magnitude = magnitude * 10;
    }
    // if (indiciesToRemove.contains(i)) {
    // // Skip this (remove)
    // continue;
    // }
    // totalJoltage += magnitude * entries.get(i);
    // magnitude = magnitude * 10;
    // }

    log(totalJoltage);
    return totalJoltage;
  }

}
