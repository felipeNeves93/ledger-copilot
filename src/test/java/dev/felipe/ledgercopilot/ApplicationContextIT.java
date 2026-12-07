package dev.felipe.ledgercopilot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.client.RestTestClient;

class ApplicationContextIT extends SharedTestContext {

  @Autowired
  private RestTestClient restTestClient;

  @Test
  void contextLoadsAndReportsHealthy() {
    restTestClient.get()
        .uri("/actuator/health")
        .exchange()
        .expectStatus().isOk()
        .expectBody()
        .jsonPath("$.status").isEqualTo("UP");
  }
}