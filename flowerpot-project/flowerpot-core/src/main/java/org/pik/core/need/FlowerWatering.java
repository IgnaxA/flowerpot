package org.pik.core.need;

import org.pik.core.need.watering.WateringInterval;

import java.time.LocalDateTime;
import java.util.Optional;

public class FlowerWatering implements Watering {
  private final LocalDateTime lastWateringTime;
  private final WateringInterval wateringInterval;

  public FlowerWatering(LocalDateTime lastWateringTime,
                        WateringInterval wateringInterval) {
    this.lastWateringTime = lastWateringTime;
    this.wateringInterval = wateringInterval;
  }

  @Override
  public Optional<LocalDateTime> findLastWateringTime() {
    return Optional.empty();
  }

  @Override
  public boolean needsWatering() {
    return false;
  }
}
