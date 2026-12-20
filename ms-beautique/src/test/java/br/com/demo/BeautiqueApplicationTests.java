package br.com.demo;

import br.com.beautique.api.BeautiqueApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = BeautiqueApplication.class)
@Transactional
class BeautiqueApplicationTests {

	@Test
	void openAppointmentNeedsNoCustomerOrProcedure(@Autowired JdbcTemplate jdbc) {
		int inserted = jdbc.update("""
			INSERT INTO beautique_schema.appointments (date_time, appointments_open)
			VALUES ('2026-01-05T14:30', true)
			""");
		assertEquals(1, inserted);
	}

}
