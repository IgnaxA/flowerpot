package org.pik.core.plant;

import lombok.Builder;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;
import org.pik.core.pot.Pot;

import java.util.Objects;

@Getter
@Builder(builderClassName = "Builder", buildMethodName = "build")
public class Plant {
  private String name;
  private PlantType plantType;
  private Pot pot;

  private Plant(final String name,
                final PlantType plantType,
                final Pot pot) {
    this.name = name;
    this.plantType = plantType;
    this.pot = pot;
  }

  public static class Builder {
    public Plant build() {
      StringUtils.isNotEmpty(this.name);
      Objects.requireNonNull(this.flowerType);
      Objects.requireNonNull(this.pot);

      return new Plant(
        this.name,
        this.flowerType,
        this.pot
      );
    }
  }
}
