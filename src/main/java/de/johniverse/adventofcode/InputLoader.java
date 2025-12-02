package de.johniverse.adventofcode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class InputLoader {

  private InputLoader() {}

  public static List<String> getInput(int tag, String filename) {
    List<String> input = new ArrayList<>();
    Path path = Path.of("src/main/resources/de/johniverse/adventofcode/Tag" + tag,
        filename + ".txt");
    try {
      input = Files.readAllLines(path);
    }  catch (IOException e) {
      e.printStackTrace();
    }
    return input;
  }
}
