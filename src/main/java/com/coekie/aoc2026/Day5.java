package com.coekie.aoc2026;

import java.util.*;

import static java.lang.Integer.parseInt;

// https://adventofcode.com/2026/day/5
public class Day5 {
  interface Button {
    long apply(long n);
  }

  private static Button replace(int a, int b) {
    return n -> {
      if (n == 0 && a == 0) return b;
      long mult = 1;
      long result = 0;
      while (n != 0) {
        long d = n % 10;
        result += mult * (d == a ? b : d);
        mult = mult * 10;
        n = n / 10;
      }
      return result;
    };
  }

  private static Button oct() {
    return n -> {
      long mult = 1;
      long result = 0;
      while (n != 0) {
        long d = n % 8;
        result += mult * d;
        mult = mult * 10;
        n = n / 8;
      }
      return result;
    };
  }

  static Button parseButton(String s) {
    return switch (s.charAt(0)) {
      case '*' -> {
        int a = parseInt(s.substring(1));
        yield (n) -> n * a;
      }
      case '/' -> {
        int a = parseInt(s.substring(1));
        yield (n) -> n / a;
      }
      case 'b' -> (n) -> n / 10;
      case 'o' -> oct();
      default -> {
        if (s.contains("->")) {
          int i = s.indexOf("->");
          yield replace(parseInt(s.substring(0, i)), parseInt(s.substring(i + 2)));
        } else {
          int i = parseInt(s);
          yield (n) -> n * 10 + i;
        }
      }
    };
  }

  private static List<Button> parseButtons(String input) {
    return Arrays.stream(input.substring(1, input.length() - 1).split("] \\["))
            .map(Day5::parseButton)
            .toList();
  }

  static long solveA(String input) {
    List<Button> buttons = parseButtons(input);
    Set<Long> results = new HashSet<>();
    for (Button b1 : buttons) {
      long n = b1.apply(0);
      results.add(n);
      for (Button b2 : buttons) {
        long m = b2.apply(n);
        results.add(m);
        for (Button b3 : buttons) {
          results.add(b3.apply(m));
        }
      }
    }
    return results.stream().mapToLong(n -> n).sum();
  }

  static long solveB(String input) {
    List<Button> buttons = parseButtons(input);
    Queue<Long> q = new ArrayDeque<>(List.of(0L));
    Set<Long> results = new HashSet<>();
    while (!q.isEmpty()) {
      long n = q.poll();
      for (Button b : buttons) {
        long m = b.apply(n);
        if (m < 10000 && results.add(m)) {
          q.add(m);
        }
      }
    }
    return results.stream().mapToLong(n -> n).sum();
  }
}
