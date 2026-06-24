package org.pik.core.need.watering.variable;

import org.pik.core.need.watering.WateringInterval;
import org.pik.core.util.Season;

public class SeasonalWateringInterval extends VariableWateringInterval {
  private final Season season;
  private final WateringInterval wateringIntervalForCurrentSeason;

  public SeasonalWateringInterval(WateringInterval wateringInterval,
                                  Season season,
                                  WateringInterval wateringIntervalForCurrentSeason) {
    super(wateringInterval);

    this.season = season;
    this.wateringIntervalForCurrentSeason = wateringIntervalForCurrentSeason;
  }

  @Override
  public long getIntervalDuration() {
    var currentSeason = Season.getCurrentSeason();

    return currentSeason == this.season
      ? this.wateringIntervalForCurrentSeason.getIntervalDuration()
      : this.wateringInterval.getIntervalDuration();
  }
}
