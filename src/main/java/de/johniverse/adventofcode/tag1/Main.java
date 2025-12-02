package de.johniverse.adventofcode.tag1;

import de.johniverse.adventofcode.InputLoader;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    List<String> input = InputLoader.getInput("tag1/input");

    // Teil1
    System.out.println("Lösung Tag1 Teil1: " + Aufgabe1.getPasswort(input));

    // Teil2
    System.out.println("Lösung Tag1 Teil2: " + Aufgabe2.getPasswort(input));
  }
}
