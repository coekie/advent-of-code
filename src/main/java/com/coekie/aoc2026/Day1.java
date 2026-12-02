package com.coekie.aoc2026;

import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.Multiset;

import java.util.Comparator;
import java.util.List;

// https://adventofcode.com/2026/day/1
public class Day1 {
  static int solveA(String input) {
    var sorted = sortedByCount(input).reversed();
    return sorted.get(0) * sorted.get(1) * sorted.get(2);
  }

  static int solveB(String input) {
    var sorted = sortedByCount(input);
    return sorted.get(0) * sorted.get(1) * sorted.get(2);
  }

  private static List<Integer> sortedByCount(String input) {
    var occurrences = input.lines()
            .map(Integer::parseInt)
            .collect(ImmutableMultiset.toImmutableMultiset());
    return occurrences.entrySet().stream()
            .sorted(Comparator.comparing(Multiset.Entry::getCount))
            .map(Multiset.Entry::getElement)
            .toList();
  }
}
