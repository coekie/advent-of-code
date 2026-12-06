package com.coekie.aoc2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day4Test {
  @Test
  public void exampleA() {
    assertEquals(3, Day4.solveA("rgbrgbrgbr"));
    assertEquals(2, Day4.solveA("?rv"));
    assertEquals(5, Day4.solveA("o??v???y"));
    assertEquals(4, Day4.solveA("??bg?v??"));
    assertEquals(1, Day4.solveA("??b?????"));
    assertEquals(1, Day4.solveA("???"));
  }

  @Test
  public void realA() {
    assertEquals(8117, Day4.solveA(InputReader.read("day4-input")));
  }

  @Test
  public void exampleB() {
    assertEquals(16, Day4.solveB("""
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r"""));
  }

  @Test
  public void realB() {
    assertEquals(1898, Day4.solveB(InputReader.read("day4-input")));
  }
}
