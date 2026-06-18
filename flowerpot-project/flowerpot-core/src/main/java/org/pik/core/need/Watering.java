package org.pik.core.need;

import java.time.LocalDateTime;
import java.util.Optional;

public interface Watering {
  Optional<LocalDateTime> findLastWateringTime();

  boolean needsWatering();
}
