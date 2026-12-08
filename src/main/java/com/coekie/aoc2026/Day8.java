package com.coekie.aoc2026;

import java.util.List;
import java.util.stream.LongStream;

import static java.lang.Integer.parseInt;
import static java.util.stream.Collectors.joining;

// https://adventofcode.com/2026/day/8
public class Day8 {
  static String solveA(String input) {
    return solve(input, 0);
  }

  static String solveB(String input) {
    return solve(input, 100000000000000L);
  }

  static String solve(String input, long extra) {
    List<String> inputs = input.lines()
        .map(line -> line.substring(line.lastIndexOf(' ') + 1))
        .toList();

    String seed = inputs.get(0);
    long start = parseInt(inputs.get(1)) + extra;
    int length = parseInt(inputs.get(2));

    return LongStream.range(start, start + length)
        .mapToObj(i -> "" + get(seed, i))
        .collect(joining());
  }

  static char get(String seed, long pos) {
    if (pos <= seed.length()) {
      return seed.charAt((int) pos - 1);
    }
    long n = n(seed.length(), pos);
    // length before step n
    long prevLen = lenAt(seed.length(), n - 1);
    // how far into the part we appended at step n is our pos
    long offset = pos - prevLen - 1;
    // how far into the part we read at step n is the source of our pos
    long revOffset = n - offset - 1;
    return get(seed, n + revOffset);
  }

  static long lenAt(long seedLen, long n) {
    return seedLen + n*(n+1)/2;
  }

  static long n(long seedLen, long pos) {
    for (long n = 0; ; n++) {
      long len = lenAt(seedLen, n);
      if (len >= pos) {
        return n;
      }
    }
  }
}
