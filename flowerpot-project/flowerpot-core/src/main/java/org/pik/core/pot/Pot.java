package org.pik.core.pot;

import lombok.Getter;

import java.util.Optional;

public record Pot(PotSize potSize) {

  public enum PotSize {
    SMALL("SMALL"),
    MEDIUM("MEDIUM"),
    LARGE("LARGE");

    @Getter
    private final String potSizeIdentifier;

    PotSize(String potSizeIdentifier) {
      this.potSizeIdentifier = potSizeIdentifier;
    }

    public static Optional<PotSize> findPotSize(String potSizeIdentifier) {
      for (var potSize : values()) {
        if (potSize.getPotSizeIdentifier().equals(potSizeIdentifier)) {
          return Optional.of(potSize);
        }
      }

      return Optional.empty();
    }
  }
}
