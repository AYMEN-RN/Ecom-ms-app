package com.aymen.ecom.customerservice;

import com.aymen.ecom.customerservice.config.CustomerConfigParams;
import com.aymen.ecom.customerservice.entities.Customer;
import com.aymen.ecom.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	// Initialise quelques clients de démonstration au démarrage
	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
		return args -> {
			customerRepository.save(Customer.builder()
					.name("Alice").email("alice@example.com")
					.build());
			customerRepository.save(Customer.builder()
					.name("Omar").email("omar@example.com")
					.build());
			customerRepository.save(Customer.builder()
					.name("Sara").email("sara@example.com")
					.build());
			customerRepository.findAll().forEach(c -> {
				System.out.println("======================");
				System.out.println(c.getId());
				System.out.println(c.getName());
				System.out.println(c.getEmail());
				System.out.println("=======================");
			});
		};
	}

}
