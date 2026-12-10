package com.coekie.aoc2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day9Test {
  @Test
  public void exampleA() {
    assertEquals(50104, Day9.solveA("""
        F-7
        |#|
        L-J"""));
    assertEquals(290521, Day9.solveA("""
        ...#..
        ......
        F...F.
        L..7..
        ......
        ...#.."""));
    assertEquals(1853455, Day9.solveA("""
        ..........
        .|.F..|...
        ..|....-..
        ...L.F-..J
        L...#...-.
        .....-...|
        ..7#L..|..
        |.........
        ..||..-.-.
        .........."""));
  }

  @Test
  public void realA() {
    assertEquals(7983854902L, Day9.solveA(InputReader.read("day9-input")));
  }

  @Test
  public void exampleB() {
    assertEquals(662985, Day9.solveB("""
        ...#..
        ......
        F...F.
        L..7..
        ......
        ...#.."""));
    assertEquals(2663193, Day9.solveB("""
        ..........
        .|.F..|...
        ..|....-..
        ...L.F-..J
        L...#...-.
        .....-...|
        ..7#L..|..
        |.........
        ..||..-.-.
        .........."""));
  }

  @Test
  public void realB() {
    assertEquals(8670422589L, Day9.solveB(InputReader.read("day9-input")));
  }
}
