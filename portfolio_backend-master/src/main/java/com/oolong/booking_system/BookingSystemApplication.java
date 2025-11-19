package com.oolong.booking_system;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@SpringBootApplication
public class BookingSystemApplication implements CommandLineRunner {

	private final DataSource dataSource;

    public BookingSystemApplication(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    public static void main(String[] args) {
		SpringApplication.run(BookingSystemApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("DataSource: " + dataSource.toString());
		final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
		restTemplate.execute("select 1");
	}
}
