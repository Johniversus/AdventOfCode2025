package de.johniverse.adventofcode.tag1;

public class Tresor {
  private int position = 50;
  private int zeroCounter = 0;
  private int pointZeroCounter = 0;

  public void drehen(char richtung, int stellen) {
    if (richtung == 'L') {
      linksDrehen(stellen);
    }
    else if (richtung == 'R') {
      rechtsDrehen(stellen);
    }
  }

  private void linksDrehen(int stellen) {
    int runden = stellen / 100;
    zeroCounter += runden;
    int rest = stellen % 100;
    int startPosition = position;

    if (position - rest < 0) {
      position = position - rest + 100;
      if (startPosition != 0 && position != 0) {
        zeroCounter++;
      }
    } else {
      position -= rest;
    }
    if (position == 0) {
      pointZeroCounter++;
      zeroCounter++;
    }
  }

  private void rechtsDrehen(int stellen) {
    int runden = stellen / 100;
    zeroCounter += runden;
    int rest = stellen % 100;
    int startPosition = position;

    if (position + rest > 99) {
      position = position + rest - 100;
      if (startPosition != 0 && position != 0) {
        zeroCounter++;
      }
    }
    else {
      position += rest;
    }
    if (position == 0) {
      pointZeroCounter++;
      zeroCounter++;
    }
  }

  public int getZeroCounter() {
    return zeroCounter;
  }

  public int getPointZeroCounter() {
    return pointZeroCounter;
  }
}
