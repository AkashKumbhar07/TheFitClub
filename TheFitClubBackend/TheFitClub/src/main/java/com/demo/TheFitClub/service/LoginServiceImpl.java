package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Login;
import com.demo.TheFitClub.repository.LoginRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService{

	@Autowired
	private LoginRepository loginrepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public Optional<Login> authenticate(String userName, String password) {
		Optional<Login> found = loginrepository.findByUserName(userName);
		if (found.isEmpty()) {
			return Optional.empty();
		}
		Login l = found.get();
		String stored = l.getPassword();
		if (stored != null && stored.startsWith("$2")) {
			return passwordEncoder.matches(password, stored) ? found : Optional.empty();
		}
		// Legacy plaintext row: accept once, then upgrade to a BCrypt hash.
		if (stored != null && stored.equals(password)) {
			l.setPassword(passwordEncoder.encode(password));
			loginrepository.save(l);
			return found;
		}
		return Optional.empty();
	}

}
