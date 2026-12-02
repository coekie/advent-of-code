package com.coekie.aoc2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day1Test {
  private static final String example = """
      57
      57
      55
      57
      76
      78
      57
      45
      43
      78
      43
      76
      43
      78
      57
      45
      57
      76
      43
      43
      76""";

  @Test
  public void exampleA() {
    assertEquals(186276, Day1.solveA(example));
  }

  @Test
  public void realA() {
    assertEquals(126865256, Day1.solveA(InputReader.read("day1-input")));
  }

  @Test
  public void exampleB() {
    assertEquals(193050, Day1.solveB(example));
  }

  @Test
  public void realB() {
    assertEquals(22929900, Day1.solveB(InputReader.read("day1-input")));
  }
}
