package de.johniverse.adventofcode.tag1;

import de.johniverse.adventofcode.InputLoader;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    List<String> input = InputLoader.getInput("tag1/input");
    Tresor tresor = new Tresor();

    for (String line : input) {
      char richtung = line.charAt(0);
      int stellen = Integer.parseInt(line.substring(1));
      tresor.drehen(richtung, stellen);
    }

    // Teil1
    System.out.println("Lösung Tag1 Teil1: " + tresor.getPointZeroCounter());

    // Teil2
    System.out.println("Lösung Tag1 Teil2: " + tresor.getZeroCounter());
  }
}
