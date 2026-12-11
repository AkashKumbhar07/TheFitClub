package com.demo.TheFitClub.security;

import com.demo.TheFitClub.model.Login;
import com.demo.TheFitClub.repository.LoginRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Creates the initial admin account from ADMIN_USERNAME / ADMIN_PASSWORD if it does not exist. */
@Component
public class AdminBootstrap implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(AdminBootstrap.class);

	private final LoginRepository repo;
	private final PasswordEncoder encoder;
	private final String username;
	private final String password;

	public AdminBootstrap(LoginRepository repo, PasswordEncoder encoder,
			@Value("${app.admin.username:admin}") String username,
			@Value("${app.admin.password:}") String password) {
		this.repo = repo;
		this.encoder = encoder;
		this.username = username;
		this.password = password;
	}

	@Override
	public void run(String... args) {
		if (password.isBlank()) {
			log.warn("ADMIN_PASSWORD is not set; skipping admin bootstrap");
			return;
		}
		if (repo.findByUserName(username).isEmpty()) {
			repo.save(new Login(0, username, encoder.encode(password), "admin"));
			log.info("Created initial admin account '{}'", username);
		}
	}
}
