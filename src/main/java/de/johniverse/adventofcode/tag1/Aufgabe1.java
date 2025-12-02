package de.johniverse.adventofcode.tag1;

import java.util.List;

public class Aufgabe1 {

  private Aufgabe1() {

  }

  public static int getPasswort(List<String> input) {
    Tresor tresor = new Tresor();

    for (String line : input) {
      char richtung = line.charAt(0);
      int stellen = Integer.parseInt(line.substring(1));
      tresor.drehen(richtung, stellen);
    }

    return tresor.getPointZeroCounter();
  }
}
