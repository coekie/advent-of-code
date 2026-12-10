package com.coekie.aoc2026;

import com.coekie.aocutil.Direction;
import com.coekie.aocutil.Grid;
import com.coekie.aocutil.Location;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.google.common.base.Preconditions.checkState;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toMap;

// https://adventofcode.com/2026/day/9
public class Day9 {
  enum Pipe {
    NS('|', Direction.N, Direction.S, 2),
    EW('-', Direction.E, Direction.W, 3),
    NE('L', Direction.N, Direction.E, 11),
    NW('J', Direction.N, Direction.W, 13),
    SW('7', Direction.S, Direction.W, 7),
    SE('F', Direction.S, Direction.E, 5);

    final char c;
    final Direction dir1;
    final Direction dir2;
    final int cost;

    Pipe(char c, Direction dir1, Direction dir2, int cost) {
      this.c = c;
      this.dir1 = dir1;
      this.dir2 = dir2;
      this.cost = cost;
    }

    boolean has(Direction dir) {
      return dir1 == dir || dir2 == dir;
    }

    Direction other(Direction dir) {
      if (dir1 == dir) {
        return dir2;
      } else if (dir2 == dir) {
        return dir1;
      } else {
        throw new RuntimeException("Going the wrong way: " + dir + " on " + this);
      }
    }
  }

  static final Map<Character, Pipe> charToPipe = Stream.of(Pipe.values())
      .collect(toMap(p -> p.c, p -> p));

  static final EnumMap<Direction, EnumSet<Pipe>> dirToPipes = Stream.of(Pipe.values())
      .flatMap(p -> Stream.of(p.dir1, p.dir2).map(d -> Map.entry(d, p)))
      .collect(Collectors.groupingBy(Map.Entry::getKey,
          () -> new EnumMap<>(Direction.class),
          Collectors.mapping(Map.Entry::getValue, Collectors.toCollection(() -> EnumSet.noneOf(Pipe.class)))));
  static final EnumMap<Direction, EnumSet<Pipe>> dirToBlockedPipes = dirToPipes.entrySet().stream()
      .map(e -> Map.entry(e.getKey(), EnumSet.complementOf(e.getValue())))
      .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> {
            throw new RuntimeException();
          },
          () -> new EnumMap<>(Direction.class)));

  static long solveA(String input) {
    Grid grid = Grid.parse(input);
    completeTrivial(grid);
    return score(grid);
  }

  static void completeTrivial(Grid grid) {
    Deque<Location> q = new ArrayDeque<>(grid.locations()
        .filter(loc -> grid.get(loc) == '.')
        .toList());
    boolean completed = completeTrivialSolution(grid, q, new ArrayDeque<>());
    checkState(completed);
  }

  static boolean completeTrivialSolution(Grid grid, Deque<Location> q, Deque<Runnable> undo) {
    while (!q.isEmpty()) {
      Location loc = q.removeFirst();
      if (grid.get(loc) == '.') {
        EnumSet<Pipe> possible = possible(grid, loc);
        if (possible.size() == 1) {
          grid.set(loc, possible.iterator().next().c);
          undo.push(() -> grid.set(loc, '.'));
          queueNeighbors(grid, loc, q);
        } else if (possible.isEmpty()) {
          return false;
        }
      }
    }
    return true;
  }

  static void queueNeighbors(Grid grid, Location loc, Deque<Location> q) {
    for (Direction dir : Direction.values()) {
      Location toQ = loc.step(dir);
      if (grid.isInBounds(toQ) && grid.get(toQ) == '.') {
        q.push(toQ);
      }
    }
  }

  /// Pipes that can be placed at the given location while staying consistent with direct neighbors
  static EnumSet<Pipe> possible(Grid grid, Location loc) {
    EnumSet<Pipe> possible = EnumSet.allOf(Pipe.class);
    for (Direction dir : Direction.values()) {
      Location n = loc.step(dir);
      char c = grid.isInBounds(n) ? grid.get(n) : '#';
      if (c != '.') {
        if (c == '#' || !charToPipe.get(c).has(dir.opposite())) {
          possible.removeAll(dirToPipes.get(dir));
        } else {
          possible.removeAll(dirToBlockedPipes.get(dir));
        }
      }
    }
    return possible;
  }

  static long score(Grid grid) {
    return grid.locations()
        .mapToLong(loc -> {
          Pipe pipe = charToPipe.get(grid.get(loc));
          return pipe == null ? 0 : pipe.cost * (1 + loc.y() + 1000L * loc.x());
        }).sum();
  }

  record Heading(Location loc, Direction dir) {}

  /// Follow a series of pipes
  static Heading follow(Grid grid, Location startLoc, Direction dir) {
    Location loc = startLoc;
    while (true) {
      char c = grid.get(loc);
      if (c == '.') {
        return new Heading(loc, dir);
      }
      Pipe pipe = charToPipe.get(c);
      dir = pipe.other(dir.opposite());
      loc = loc.step(dir);

      if (loc.equals(startLoc)) {
        throw new RuntimeException("loop!");
      }
    }
  }

  static boolean hasLoop(Grid grid, Area area, Location startLoc, Direction dir) {
    Location loc = startLoc;
    while (true) {
      Pipe pipe = charToPipe.get(grid.get(loc));
      dir = pipe.other(dir.opposite());
      loc = loc.step(dir);
      if (loc.equals(startLoc)) {
        return true;
      }
      if (area.ports.containsKey(loc)) {
        return false;
      }
    }
  }

  static Port followToPort(Grid grid, Area area, Location loc, Direction dir) {
    while (true) {
      Pipe pipe = charToPipe.get(grid.get(loc));
      dir = pipe.other(dir.opposite());
      loc = loc.step(dir);
      Port found = area.ports.get(loc);
      if (found != null) {
        return found;
      }
    }
  }

  static List<Area> buildAreas(Grid grid) {
    List<Area> areas = new ArrayList<>();
    Map<Location, Area> locToArea = new HashMap<>();

    // Build areas and Area.ports
    grid.locations().forEach(loc1 -> {
      if (grid.get(loc1) == '.' && !locToArea.containsKey(loc1)) {
        Area area = new Area();
        areas.add(area);
        Deque<Location> q = new ArrayDeque<>();
        q.add(loc1);
        while (!q.isEmpty()) {
          Location loc = q.pop();
          if (!locToArea.containsKey(loc)) {
            locToArea.put(loc, area);
            area.locations.add(loc);
            for (Direction dir : Direction.values()) {
              Location toQ = loc.step(dir);
              if (grid.isInBounds(toQ)) {
                char neighborC = grid.get(toQ);
                if (neighborC == '.') {
                  q.push(toQ);
                } else if (charToPipe.containsKey(neighborC) && charToPipe.get(neighborC).has(dir.opposite())) {
                  area.ports.put(loc, new Port(area, loc, dir));
                }
              }
            }
          }
        }
      }
    });

    // Populate Port.counterPart
    for (Area area : areas) {
      for (Port port : area.ports.values()) {
        Heading end = follow(grid, port.location.step(port.direction), port.direction);
        Port endPort = requireNonNull(locToArea.get(end.loc).ports.get(end.loc));
        checkState(endPort.counterPart == null || endPort.counterPart == port);
        port.counterPart = endPort;
      }
    }

    // Populate Area.solutions
    for (Area area : areas) {
      buildAreaSolutions(grid, area);
    }

    return areas;
  }

  /// Populate [Area#solutions]: find all the solutions for pipes in the area
  static void buildAreaSolutions(Grid grid, Area area) {
    Location loc = area.locations.stream()
        .filter(l -> grid.get(l) == '.')
        .findAny().orElse(null);
    // if there are no empty location left in the area, then we found a candidate AreaSolution
    if (loc == null) {
      Map<Location, Character> fill = area.locations.stream()
          .collect(toMap(l -> l, grid::get));
      Map<Port, Port> portMap = area.ports.values().stream()
          .collect(toMap(p -> p, p -> followToPort(grid, area, p.location, p.direction.opposite())));

      // don't allow loops within areas
      if (area.locations.stream().filter(ll -> !area.ports.containsKey(ll)).anyMatch(ll ->
          hasLoop(grid, area, ll, charToPipe.get(grid.get(ll)).dir1.opposite()))) {
        return;
      }

      // optimization: don't consider solutions where a port loops back to itself
      if (area.ports.values().stream().anyMatch(p -> portMap.get(p) == p.counterPart)) {
        return;
      }

      area.solutions.add(new AreaSolution(portMap, fill));
      return;
    }

    // try all values for `loc`, fill in what trivially follows from it,
    // and recurse to fill in any remaining locations in the area
    for (Pipe pipe : possible(grid, loc)) {
      Deque<Runnable> undo = new ArrayDeque<>();
      grid.set(loc, pipe.c);
      undo.push(() -> grid.set(loc, '.'));
      Deque<Location> q = new ArrayDeque<>();
      queueNeighbors(grid, loc, q);
      if (completeTrivialSolution(grid, q, undo)) {
        buildAreaSolutions(grid, area);
      }
      while (!undo.isEmpty()) {
        undo.pop().run();
      }
    }
  }

  /// An area of unknown values; a bunch of connected '.'s
  static class Area {
    final List<Location> locations = new ArrayList<>();
    final Map<Location, Port> ports = new HashMap<>();
    final List<AreaSolution> solutions = new ArrayList<>();
  }

  /// Place where a pipe connects to an area (where e.g. a '-' and a '.' meet).
  static class Port {
    final Area area;
    final Location location;
    final Direction direction;
    Port counterPart;

    Port(Area area, Location location, Direction direction) {
      this.area = area;
      this.location = location;
      this.direction = direction;
    }
  }

  /// One of the possible ways to consistently fill in one [Area]
  record AreaSolution(Map<Port, Port> portMap, Map<Location, Character> fill) {
  }

  static long solveB(String input) {
    Grid grid = Grid.parse(input);
    completeTrivial(grid);

    List<Area> areas = buildAreas(grid);
    boolean simplify;
    do {
      simplify = false;
      for (Area a : areas) {
        List<Map.Entry<Location, Character>> fixed = a.solutions.getFirst().fill.entrySet().stream()
            .filter(e -> a.solutions.stream()
                .allMatch(s -> s.fill.entrySet().contains(e)))
            .toList();
        if (!fixed.isEmpty()) {
          fixed.forEach(e -> grid.set(e.getKey(), e.getValue()));
          simplify = true;
        }
      }
      areas = buildAreas(grid);
    } while (simplify);

    if (!areas.isEmpty()) {
      // This is where we would have to search/bruteforce a solution in the remaining AreaSolutions...
      // but with the given problems we never get here; the simplification step above already solved every case.
      // So we never actually get here. But if we'd remove the simplification; then this still solves it
      // (but is too slow on the large input)
      Map<Area, AreaSolution> chosen = new HashMap<>();
      Port firstPort = areas.getFirst().ports.values().iterator().next();
      int todoPorts = areas.stream().mapToInt(a -> a.ports.size()).sum();
      solve(firstPort, todoPorts, chosen, firstPort);
      for (AreaSolution sol : chosen.values()) {
        sol.fill.forEach(grid::set);
      }
    }

    return score(grid);
  }

  static boolean solve(Port firstPort, int todoPorts, Map<Area, AreaSolution> chosen, Port port) {
    if (chosen.containsKey(port.area)) {
      if (port == firstPort) {
        return todoPorts == 0;
      }
      AreaSolution areaSolution = chosen.get(port.area);
      return solve(firstPort, todoPorts - 2, chosen, areaSolution.portMap.get(port).counterPart);
    }

    for (AreaSolution areaSolution : port.area.solutions) {
      chosen.put(port.area, areaSolution);
      if (solve(firstPort, todoPorts - 2, chosen, areaSolution.portMap.get(port).counterPart)) {
        return true;
      }
      chosen.remove(port.area);
    }

    return false;
  }
}
