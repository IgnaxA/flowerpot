package org.pik.core.need.watering;

import org.pik.core.need.dto.ConstantWateringContainer;

public class ConstantWateringInterval implements WateringInterval {
  private final ConstantWateringContainer constantWateringContainer;

  private final StableValue<Long> wateringIntervalInMinutes = StableValue.of();

  public ConstantWateringInterval(ConstantWateringContainer constantWateringContainer) {
    this.constantWateringContainer = constantWateringContainer;
  }

  @Override
  public long getIntervalDuration() {
    return this.wateringIntervalInMinutes.orElseSet(this::calculateWateringInterval);
  }

  private long calculateWateringInterval() {
    final var hoursInDay = 24L;
    final var minutesInHour = 60L;

    var daysBetweenWatering = this.processWateringInterval(this.constantWateringContainer.getDaysBetweenWatering());
    var hoursBetweenWatering = this.processWateringInterval(this.constantWateringContainer.getHoursBetweenWatering());
    var minutesBetweenWatering = this.processWateringInterval(this.constantWateringContainer.getMinutesBetweenWatering());

    return daysBetweenWatering * hoursInDay +
      hoursBetweenWatering * minutesInHour +
      minutesBetweenWatering;
  }

  private long processWateringInterval(Long wateringInterval) {
    return wateringInterval != null
      ? wateringInterval
      : 0L;
  }
}
