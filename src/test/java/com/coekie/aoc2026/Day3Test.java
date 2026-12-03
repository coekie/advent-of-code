package com.coekie.aoc2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day3Test {
  @Test
  public void exampleA1() {
    assertEquals(1, Day3.solveA("""
            #...#
            .....
            .....
            .....
            #...#"""));
    assertEquals(1, Day3.solveA("""
            .#..#
            .....
            .....
            .#..#
            .....
            """));
    assertEquals(1, Day3.solveA("""
            .....
            .....
            .##..
            .##..
            ....."""));
    assertEquals(1, Day3.solveA("""
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#"""));
  }

  @Test
  public void exampleA2() {
    assertEquals(2, Day3.solveA("""
            #..#
            .##.
            .##.
            #..#"""));
    assertEquals(2, Day3.solveA("""
            #...#
            .....
            ..#.#
            .....
            #.#.#"""));
    assertEquals(2, Day3.solveA("""
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#"""));
    assertEquals(2, Day3.solveA("""
            .##..
            .##.#
            .....
            #.##.
            ..##."""));
  }

  @Test
  public void exampleAMore() {
    assertEquals(5, Day3.solveA("""
            #.#.#
            .....
            #.#.#
            .....
            #.#.#"""));
    assertEquals(30, Day3.solveA("""
            #####
            #####
            #####
            #####
            #####"""));
  }

  @Test
  public void realA() {
    assertEquals(290, Day3.solveA(InputReader.read("day3-input")));
  }

  @Test
  public void exampleB1() {
    assertEquals(1, Day3.solveB("""
            #...#
            .....
            .....
            .....
            #...#"""));
    assertEquals(1, Day3.solveB("""
            .#...
            ....#
            .....
            #....
            ...#."""));
    assertEquals(1, Day3.solveB("""
            ..#..
            .....
            #...#
            .....
            ..#.."""));
    assertEquals(1, Day3.solveB("""
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#...."""));
  }

  @Test
  public void exampleB6() {
    assertEquals(6, Day3.solveB("""
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#"""));
    assertEquals(6, Day3.solveB("""
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#.."""));
  }

  @Test
  public void exampleBMore() {
    assertEquals(5, Day3.solveB("""
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#"""));
    assertEquals(196, Day3.solveB("""
            #######
            #######
            #######
            #######
            #######
            #######
            #######"""));
  }

  @Test
  public void realB() {
    assertEquals(1115, Day3.solveB(InputReader.read("day3-input")));
  }
}
