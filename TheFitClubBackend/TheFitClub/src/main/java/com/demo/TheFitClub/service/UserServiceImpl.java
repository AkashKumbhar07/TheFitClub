package com.demo.TheFitClub.service;

import com.demo.TheFitClub.dto.RegisterUserRequest;
import com.demo.TheFitClub.model.Login;
import com.demo.TheFitClub.model.User;
import com.demo.TheFitClub.repository.LoginRepository;
import com.demo.TheFitClub.repository.UserRepository;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
		
	@Autowired
	private UserRepository userrepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private LoginRepository loginrepository;

	@Override
	public List<User> findAll() {
		
		return userrepository.findAll();
	}

	@Override
	public Optional<User> getById(int login_id) {
		return userrepository.findUserById(login_id);
		
	}

	@Override
	public void register(RegisterUserRequest req) {
		if (loginrepository.existsByUserName(req.login().userName())) {
			throw new DataIntegrityViolationException("Username already taken");
		}
		User u = new User();
		u.setName(req.name());
		u.setGender(req.gender());
		u.setEmail(req.email());
		u.setDOB(req.dob());
		u.setPhoneNo(req.phoneNo());
		u.setCity(req.city());
		u.setCountry(req.country());
		u.setWeight(req.weight());
		u.setFitnessGoal(req.fitnessGoal());
		u.setDietPreference(req.dietPreference());
		u.setLogin(new Login(0, req.login().userName(), passwordEncoder.encode(req.login().password()), "user"));
		userrepository.save(u);
	}

	@Override
	@Transactional
	public void updateTrainerId(int user_id, int trainer_id) {
		userrepository.updateTrainerId(user_id,trainer_id);
		
	}
	
	@Override
	public Optional<List<User>> getUserByTrainer(int trainer_id) {
		Optional<List<User>> ulist=userrepository.getUserByTrainerId(trainer_id);
		
		if(ulist.isEmpty()) {
			return Optional.empty();
		}else
		return ulist;
	}

	@Override
	public Optional<User> getByUserId(int user_id) {
		
		return userrepository.findById(user_id);
	}
	
	
}
