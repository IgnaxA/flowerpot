package org.pik.core.plant;

import org.apache.commons.lang3.StringUtils;

public record PlantType(String name) {
  public PlantType {
    StringUtils.isNotEmpty(name);
  }
}
