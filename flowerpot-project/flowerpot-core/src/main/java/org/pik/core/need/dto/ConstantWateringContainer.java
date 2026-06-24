package org.pik.core.need.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ConstantWateringContainer {
  private Long daysBetweenWatering;
  private Long hoursBetweenWatering;
  private Long minutesBetweenWatering;
}
