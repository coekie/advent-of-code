package com.coekie.aoc2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day2Test {
  @Test
  public void exampleA() {
    assertEquals(16, Day2.solveA("obbvb"));
    assertEquals(11, Day2.solveA("roygbv"));
    assertEquals(30, Day2.solveA("vbgyor"));
    assertEquals(35, Day2.solveA("vvvvvv"));
  }

  @Test
  public void realA() {
    assertEquals(3926, Day2.solveA(InputReader.read("day2-input")));
  }

  @Test
  public void exampleB() {
    assertEquals(32, Day2.solveB("rybryb"));
    assertEquals(33, Day2.solveB("vrvbvg"));
    assertEquals(55, Day2.solveB("groovyyoyo"));
    assertEquals(103, Day2.solveB("roygbvroygbvroygbv"));
  }

  @Test
  public void realB() {
    assertEquals(6259, Day2.solveB(InputReader.read("day2-input")));
  }
}
