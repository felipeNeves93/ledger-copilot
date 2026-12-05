package dev.felipe.ledgercopilot;

import org.springframework.boot.SpringApplication;

public class TestLedgercopilotApplication {

	public static void main(String[] args) {
		SpringApplication.from(LedgercopilotApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
