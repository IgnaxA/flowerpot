package org.pik.core.pot;

public record Pot(PotSize potSize) {

  public enum PotSize {
    SMALL, MEDIUM, LARGE
  }
}
