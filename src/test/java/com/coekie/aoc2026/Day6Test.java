package com.coekie.aoc2026;

import org.apache.commons.geometry.euclidean.twod.Vector2D;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day6Test {

  public static final String example = """
          7-8
          6-9,8
          1-4,6
          5-7,6,2
          9-2,4
          3-1
          8-3""";

  @Test
  public void exampleA() {
    assertEquals(6, Day6.solveA(example));
  }

  @Test
  public void realA() {
    assertEquals(1196, Day6.solveA(InputReader.read("day6-input")));
  }

  @Test
  public void exampleB() {
    assertEquals(Vector2D.of(12,22),
            Day6.solveB(example, Vector2D.of(11,20), Vector2D.of(10,22), Vector2D.of(12, 20), 7));
  }

  @Test
  public void realB() {
    assertEquals(Vector2D.of(46, 40),
            Day6.solveB(InputReader.read("day6-input"), Vector2D.of(47,30), Vector2D.of(29,59), Vector2D.of(56,35),
                    2026));
  }
}
