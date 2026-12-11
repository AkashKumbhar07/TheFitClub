package com.demo.TheFitClub.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.TheFitClub.Repository.loginRepository;
import com.demo.TheFitClub.model.login;

@Service
public class loginServiceImpl implements loginService{

	@Autowired
	private loginRepository loginrepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public Optional<login> authenticate(String userName, String password) {
		Optional<login> found = loginrepository.findByUserName(userName);
		if (found.isEmpty()) {
			return Optional.empty();
		}
		login l = found.get();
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
