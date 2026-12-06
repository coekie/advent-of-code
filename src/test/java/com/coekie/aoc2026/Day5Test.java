package com.coekie.aoc2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day5Test {
  @Test
  public void buttons() {
    assertEquals(3, Day5.parseButton("3").apply(0));
    assertEquals(43, Day5.parseButton("3").apply(4));
    assertEquals(1353, Day5.parseButton("*11").apply(123));
    assertEquals(16, Day5.parseButton("/7").apply(118));
    assertEquals(808, Day5.parseButton("1->8").apply(101));
    assertEquals(173, Day5.parseButton("2->7").apply(123));
    assertEquals(1, Day5.parseButton("0->1").apply(1));
    assertEquals(173, Day5.parseButton("oct").apply(123));
    assertEquals(255, Day5.parseButton("oct").apply(173));
    assertEquals(2, Day5.parseButton("bksp").apply(26));
  }

  @Test
  public void exampleA() {
    assertEquals(4268, Day5.solveA("[9] [*9] [/2] [1->9] [oct] [bksp]"));
  }

  @Test
  public void realA() {
    assertEquals(15355, Day5.solveA(InputReader.read("day5-input")));
  }

  @Test
  public void exampleB() {
    assertEquals(35332647, Day5.solveB("[9] [*9] [/2] [1->9] [oct] [bksp]"));
  }

  @Test
  public void realB() {
    assertEquals(43548514, Day5.solveB(InputReader.read("day5-input")));
  }
}
