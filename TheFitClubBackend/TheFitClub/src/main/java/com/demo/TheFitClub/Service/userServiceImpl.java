package com.demo.TheFitClub.Service;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.TheFitClub.Repository.userRepository;
import com.demo.TheFitClub.Repository.loginRepository;
import com.demo.TheFitClub.model.users;

@Service
public class userServiceImpl implements userService {
		
	@Autowired
	private userRepository userrepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private loginRepository loginrepository;

	@Override
	public List<users> findAll() {
		
		return userrepository.findAll();
	}

	@Override
	public Optional<users> getById(int login_id) {
		return userrepository.findUserById(login_id);
		
	}

	@Override
	public void addUser(users u) {
		if (u.getLogin() == null || u.getLogin().getPassword() == null) {
			throw new IllegalArgumentException("Login details are required");
		}
		if (loginrepository.existsByUserName(u.getLogin().getUserName())) {
			throw new DataIntegrityViolationException("Username already taken");
		}
		u.getLogin().setPassword(passwordEncoder.encode(u.getLogin().getPassword()));
		u.getLogin().setRole("user");
		userrepository.save(u);
		
	}

	@Override
	@Transactional
	public void updateTrainerId(int user_id, int trainer_id) {
		userrepository.updateTrainerId(user_id,trainer_id);
		
	}
	
	@Override
	public Optional<List<users>> getUserByTrainer(int trainer_id) {
		Optional<List<users>> ulist=userrepository.getUserByTrainerId(trainer_id);
		
		if(ulist.isEmpty()) {
			return Optional.empty();
		}else
		return ulist;
	}

	@Override
	public Optional<users> getByUserId(int user_id) {
		
		return userrepository.findById(user_id);
	}
	
	
}
