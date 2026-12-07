package com.coekie.aoc2026;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import org.apache.commons.geometry.euclidean.twod.AffineTransformMatrix2D;
import org.apache.commons.geometry.euclidean.twod.Vector2D;

import java.util.*;

import static com.google.common.collect.Iterables.getOnlyElement;
import static java.lang.Integer.parseInt;

// https://adventofcode.com/2026/day/6
public class Day6 {
  static int solveA(String input) {
    Multimap<Integer, Integer> connections = parseConnections(input);

    Set<Integer> remaining = new HashSet<>(connections.keySet());
    List<Integer> next = connections.keySet().stream()
            .filter(i -> connections.get(i).size() != 4)
            .toList();
    while (remaining.size() != 1) {
      next.forEach(remaining::remove);
      next = next.stream()
              .flatMap(i -> connections.get(i).stream())
              .filter(remaining::contains)
              .toList();
    }

    return getOnlyElement(remaining);
  }

  private static Multimap<Integer, Integer> parseConnections(String input) {
    Multimap<Integer, Integer> connections = HashMultimap.create();
    input.lines().forEach(line -> {
      String[] split = line.split("-", 2);
      int from = parseInt(split[0]);
      String[] splitTo = split[1].split(",");
      for (String toStr : splitTo) {
        int to = parseInt(toStr);
        connections.put(from, to);
        connections.put(to, from);
      }
    });
    return connections;
  }

  static Vector2D solveB(String input, Vector2D one, Vector2D two, Vector2D three, int find) {
    Multimap<Integer, Integer> connections = parseConnections(input);
    int size = (int) Math.sqrt(connections.keySet().size());


    // assign coordinates in my own coordinate system, as we explore the lights
    Map<Integer, Vector2D> coords = new HashMap<>();
    // first build the first row: start at a corner, then follow a side by visiting new lights
    // that have fewer than 4 connections.
    Integer at = connections.keySet().stream()
            .filter(i -> connections.get(i).size() == 2)
            .findFirst().orElseThrow();
    List<Integer> row = new ArrayList<>(size);
    row.add(at);
    coords.put(at, Vector2D.of(0, 0));
    for (int i = 1; i < size; i++) {
      at = connections.get(at).stream()
              .filter(l -> !coords.containsKey(l) && connections.get(l).size() != 4)
              .findFirst().orElseThrow();
      row.add(at);
      coords.put(at, Vector2D.of(i, 0));
    }
    // next rows: for each in previous row, find neighbor we haven't used yet
    for (int y = 1; y < size; y++) {
      for (int x = 0; x < size; x++) {
        at = connections.get(row.get(x)).stream()
                .filter(l -> !coords.containsKey(l))
                .findFirst().orElseThrow();
        row.set(x, at);
        coords.put(at, Vector2D.of(x, y));
      }
    }

    Vector2D myOne = coords.get(1);
    Vector2D myTwo = coords.get(2);
    Vector2D myThree = coords.get(3);

    // make mapping from "my" source coordinates to given destination coordinate system
    AffineTransformMatrix2D src = AffineTransformMatrix2D.fromColumnVectors(
            myOne.vectorTo(myTwo), myOne.vectorTo(myThree), myOne);
    AffineTransformMatrix2D dest = AffineTransformMatrix2D.fromColumnVectors(
            one.vectorTo(two), one.vectorTo(three), one);
    AffineTransformMatrix2D transform = dest.multiply(src.inverse());

    return transform.apply(coords.get(find));
  }
}
