package com.example.Practice2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Practice2Application {

	private static final Logger logger = LoggerFactory.getLogger(Practice2Application.class);


	public static void main(String[] args) {
		SpringApplication.run(Practice2Application.class, args);
	}

	@Bean
	public CommandLineRunner demo(CustomerRepository repo){
		return (args) -> {
			repo.save(new Customer("Jack", "Bauer"));
			repo.save(new Customer("Chloe", "O'Brian"));
			repo.save(new Customer("Kim", "Bauer"));
			repo.save(new Customer("David", "Palmer"));
			repo.save(new Customer("Michelle", "Dessler"));

			logger.info("Customers found with findAll():");
			logger.info("-------------------------------");
			repo.findAll().forEach(customer -> {
				logger.info(customer.toString());
			});
			logger.info("");

			Customer customer = repo.findById(1L);
			logger.info("Customer found with findById(1L):");
			logger.info("--------------------------------");
			logger.info(customer.toString());
			logger.info("");

			logger.info("Customer found with findByLastName('Bauer'):");
			logger.info("--------------------------------------------");
			repo.findByLastName("Bauer").forEach(bauer -> {
				logger.info(bauer.toString());
			});
			logger.info("");
		};
	}

}
