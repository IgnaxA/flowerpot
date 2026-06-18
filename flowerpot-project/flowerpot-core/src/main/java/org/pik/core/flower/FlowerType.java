package org.pik.core.flower;

import org.apache.commons.lang3.StringUtils;

public record FlowerType(String name) {
  public FlowerType {
    StringUtils.isNotEmpty(name);
  }
}
