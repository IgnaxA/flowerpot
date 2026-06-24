package org.pik.core.util;

import lombok.Getter;

import java.time.LocalDate;
import java.util.Optional;

public enum Season {
  WINTER("WINTER"),
  SPRING("SPRING"),
  SUMMER("SUMMER"),
  FALL("FALL");

  @Getter
  private final String seasonIdentifier;

  Season(String seasonIdentifier) {
    this.seasonIdentifier = seasonIdentifier;
  }

  public static Optional<Season> findSeason(String seasonIdentifier) {
    for (var season : values()) {
      if (season.getSeasonIdentifier().equals(seasonIdentifier)) {
        return Optional.of(season);
      }
    }

    return Optional.empty();
  }

  public static Season getCurrentSeason() {
    var currentMonth = LocalDate.now().getMonth();

    return switch (currentMonth) {
      case DECEMBER, JANUARY, FEBRUARY -> Season.WINTER;
      case MARCH, APRIL, MAY -> Season.SPRING;
      case JUNE, JULY, AUGUST -> Season.SUMMER;
      case SEPTEMBER, OCTOBER, NOVEMBER -> Season.FALL;
    };
  }
}
