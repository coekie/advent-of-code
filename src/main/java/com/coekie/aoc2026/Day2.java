package com.coekie.aoc2026;

// https://adventofcode.com/2026/day/2
public class Day2 {
  private static final String colors = "roygbv";

  static int solveA(String input) {
    int currentColor = 0;
    int totalDistance = 0;
    for (char c : input.trim().toCharArray()) {
      int waypointColor = colors.indexOf(c);
      totalDistance += distance(waypointColor, currentColor);
      currentColor = waypointColor;
    }
    return totalDistance;
  }

  private static int distance(int fromColor, int toColor) {
    return fromColor > toColor ? fromColor - toColor : fromColor + 6 - toColor;
  }

  static int solveB(String input) {
    int[] counts = new int[colors.length()];
    for (char c : input.trim().toCharArray()) {
      counts[colors.indexOf(c)]++;
    }

    int currentColor = 0;
    int totalDistance = 0;
    for (int step = 0; step < input.length(); step++) {
      for (int choice = 0; choice < 6; choice++) {
        int waypointColor = Math.floorMod(currentColor - choice, 6);
        if (counts[waypointColor] > 0) {
          counts[waypointColor]--;
          totalDistance += distance(waypointColor, currentColor);
          currentColor = waypointColor;
          break;
        }
      }
    }
    return totalDistance;
  }
}
