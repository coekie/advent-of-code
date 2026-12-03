package com.coekie.aoc2026;

import java.util.BitSet;
import java.util.List;

// https://adventofcode.com/2026/day/3
public class Day3 {
  /// Grid in a bitset.
  /// Every row is followed by an empty row of bits, so that we can do bitwise
  /// operations on shifted grids without worrying about wrapping.
  record BitGrid(BitSet bitset, int size) {
    BitGrid(int size) {
      this(new BitSet(size * size * 2), size);
    }

    BitGrid copy() {
      return new BitGrid((BitSet) bitset.clone(), size);
    }

    int bitsPerLine() {
      return size * 2;
    }

    void set(int x, int y) {
      bitset.set(y * bitsPerLine() + x);
    }

    /// bitwise `and` with a grid shifted by (dx,dy)
    void and(int dx, int dy) {
      int offset = dx + dy * bitsPerLine();
      if (offset > bitset.size()) {
        bitset.clear();
      } else {
        bitset.and(bitset.get(offset, bitset.size()));
      }
    }
  }

  static BitGrid parse(String input) {
    List<String> lines = input.lines().toList();
    BitGrid grid = new BitGrid(lines.size());
    for (int y = 0; y < grid.size(); y++) {
      String line = lines.get(y);
      for (int x = 0; x < line.length(); x++) {
        if (line.charAt(x) == '#') {
          grid.set(x, y);
        }
      }
    }
    return grid;
  }

  static int solveA(String input) {
    BitGrid grid = parse(input);

    int total = 0;
    for (int squareSize = 1; squareSize < grid.size; squareSize++) {
      BitGrid a = grid.copy();
      a.and(squareSize, 0);
      a.and(0, squareSize);
      total += a.bitset.cardinality();
    }

    return total;
  }

  static int solveB(String input) {
    BitGrid grid = parse(input);

    int total = 0;
    for (int d1 = 1; d1 < grid.size; d1++) {
      for (int d2 = 0; d2 < grid.size - d1; d2++) {
        BitGrid a = grid.copy();
        a.and(d1, d2);
        a.and(-d2, d1);
        total += a.bitset.cardinality();
      }
    }

    return total;
  }
}
