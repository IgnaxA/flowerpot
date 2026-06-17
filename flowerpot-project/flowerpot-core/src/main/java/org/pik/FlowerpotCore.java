package org.pik;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class FlowerpotCore {

  void main(String[] args) {
    var _ = new SpringApplicationBuilder()
      .sources(FlowerpotCore.class)
      .run(args);
  }
}
