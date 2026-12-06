package com.coekie.aoc2026;

import java.util.stream.IntStream;

// https://adventofcode.com/2026/day/4
public class Day4 {

  static int solveA(String input) {
    return input.lines().mapToInt(Day4::solveA1).sum();
  }

  private static int solveA1(String s) {
    char[] colors = s.toCharArray();
    return IntStream.range(1, colors.length + 1)
            .filter(p -> matchesPattern(colors, p))
            .findFirst()
            .orElseThrow();
  }

  private static boolean matchesPattern(char[] colors, int pattern) {
    for (int start = 0; start < pattern; start++) {
      char color = 0;
      for (int i = start; i < colors.length; i += pattern) {
        if (colors[i] != '?') {
          if (color != 0 && color != colors[i]) {
            return false;
          }
          color = colors[i];
        }
      }
    }
    return true;
  }

  static int solveB(String input) {
    return solveA1(input.replace("\n", ""));
  }
}
