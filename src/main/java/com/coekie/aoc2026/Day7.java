package com.coekie.aoc2026;

import com.coekie.aocutil.Location;
import org.ojalgo.optimisation.ExpressionsBasedModel;
import org.ojalgo.optimisation.Variable;

import java.util.HashMap;
import java.util.Map;

// https://adventofcode.com/2026/day/7
public class Day7 {
  static Location solveA(String input) {
    return solve(input, "SHOVEL");
  }

  static Location solveB(String input) {
    return solve(input, "X");
  }

  private static Location solve(String input, String toSolve) {
    // solve x and y coordinates as two separate sets of linear equations
    ExpressionsBasedModel modelX = new ExpressionsBasedModel();
    ExpressionsBasedModel modelY = new ExpressionsBasedModel();
    Map<String, Variable> x = new HashMap<>();
    Map<String, Variable> y = new HashMap<>();
    var m = new Object() {
      Variable x(String name) {
        return x.computeIfAbsent(name, modelX::newRealVariable);
      }

      Variable y(String name) {
        return y.computeIfAbsent(name, modelY::newRealVariable);
      }
    };

    input.lines().forEach(line -> {
      String[] words = line.split("[ ,]");
      if (words[2].equals("at")) { // "A is at x,y"
        // a = (x,y)
        modelX.newConstraint(line).set(m.x(words[0]), 1).level(words[3]);
        modelY.newConstraint(line).set(m.y(words[0]), 1).level(words[4]);
      } else if (words[4].equals("from")) { // "A is x,y from B"
        // a - b = (x,y)
        modelX.newConstraint(line).set(m.x(words[0]), 1).set(m.x(words[5]), -1).level(words[2]);
        modelY.newConstraint(line).set(m.y(words[0]), 1).set(m.y(words[5]), -1).level(words[3]);
      } else if (words[2].equals("between")) { // "A is between B and C"
        // 2a - b - c = 0
        modelX.newConstraint(line).set(m.x(words[0]), 2).set(m.x(words[3]), -1).set(m.x(words[5]), -1).level(0);
        modelY.newConstraint(line).set(m.y(words[0]), 2).set(m.y(words[3]), -1).set(m.y(words[5]), -1).level(0);
      }
    });
    modelX.minimise();
    modelY.minimise();
    return new Location(x.get(toSolve).getValue().intValueExact(), y.get(toSolve).getValue().intValueExact());
  }
}
