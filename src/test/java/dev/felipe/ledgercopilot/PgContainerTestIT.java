package dev.felipe.ledgercopilot;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

class PgContainerTestIT extends SharedTestContext {

  @Autowired
  private JdbcTemplate jdbcTemplate;

  @Test
  void checkPostgresInitialization() {
    var ping = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
    var version = jdbcTemplate.queryForObject("SELECT version()", String.class);

    assertThat(ping).isEqualTo(1);
    assertThat(version).startsWith("PostgreSQL");
  }
}