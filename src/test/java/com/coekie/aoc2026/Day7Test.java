package com.coekie.aoc2026;

import com.coekie.aocutil.Location;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day7Test {
  @Test
  public void exampleA() {
    assertEquals(new Location(10185, 13797), Day7.solveA("""
        A is at 10606,13707
        B is +17,-161 from A
        C is -91,+60 from D
        E is at 10379,13888
        G is +0,-0 from H
        SHOVEL is between F and C
        F is at 9960,13817
        D is between E and B"""));
  }

  @Test
  public void realA() {
    assertEquals(new Location(15684, 14878), Day7.solveA(InputReader.read("day7-input")));
  }

  @Test
  public void realB() {
    assertEquals(new Location(13766, 10475), Day7.solveB(InputReader.read("day7-input")));
  }
}
