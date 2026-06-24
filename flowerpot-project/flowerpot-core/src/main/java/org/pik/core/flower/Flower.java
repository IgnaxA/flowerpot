package org.pik.core.flower;

import lombok.Builder;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;
import org.pik.core.pot.Pot;

import java.util.Objects;

@Getter
@Builder(builderClassName = "Builder", buildMethodName = "build")
public class Flower {
  private String name;
  private FlowerType flowerType;
  private Pot pot;

  private Flower(final String name,
                 final FlowerType flowerType,
                 final Pot pot) {
    this.name = name;
    this.flowerType = flowerType;
    this.pot = pot;
  }

  public static class Builder {
    public Flower build() {
      StringUtils.isNotEmpty(this.name);
      Objects.requireNonNull(this.flowerType);
      Objects.requireNonNull(this.pot);

      return new Flower(
        this.name,
        this.flowerType,
        this.pot
      );
    }
  }
}
