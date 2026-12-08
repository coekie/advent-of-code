package com.coekie.aoc2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day8Test {

  @Test
  public void exampleA() {
    assertEquals("dceacbed", Day8.solveA("""
        Seed: abcde
        Password start: 60
        Password length: 8"""));
  }

  @Test
  public void realA() {
    assertEquals("hfdwnrcnqcdwnqhf", Day8.solveA(InputReader.read("day8-input")));
  }

  @Test
  public void exampleB() {
    assertEquals("edebcaac", Day8.solveB("""
        Seed: abcde
        Password start: 60
        Password length: 8"""));
  }

  @Test
  public void realB() {
    assertEquals("rchfddcqnrchfnwd", Day8.solveB(InputReader.read("day8-input")));
  }
}
