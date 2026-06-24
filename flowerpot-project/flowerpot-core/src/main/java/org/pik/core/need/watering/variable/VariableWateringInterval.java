package org.pik.core.need.watering.variable;

import org.pik.core.need.watering.WateringInterval;

public abstract class VariableWateringInterval implements WateringInterval {
  protected final WateringInterval wateringInterval;

  protected VariableWateringInterval(WateringInterval wateringInterval) {
    this.wateringInterval = wateringInterval;
  }
}
