package de.johniverse.adventofcode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class InputLoader {
  public static List<String> getInput(String path) {
    List<String> input = new ArrayList<>();
    try {
      input = Files.readAllLines(Path.of("src/main/resources/de/johniverse/adventofcode/" + path + ".txt"));
    }  catch (IOException e) {
      e.printStackTrace();
    }
    return input;
  }
}
