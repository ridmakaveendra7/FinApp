package com.sec.finapp;

import com.sec.finapp.model.User;
import com.sec.finapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FinappApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinappApplication.class, args);
	}

	@Bean
    CommandLineRunner createUser(
			UserRepository userRepository,
			PasswordEncoder passwordEncoder) {

		return args -> {

			if (userRepository.findByUserName("ridma").isEmpty()) {

				User user = new User();

				user.setUserName("ridma");
				user.setPassword(
						passwordEncoder.encode("password123"));
				user.setRole("USER");

				userRepository.save(user);
			}
		};
	}
}
