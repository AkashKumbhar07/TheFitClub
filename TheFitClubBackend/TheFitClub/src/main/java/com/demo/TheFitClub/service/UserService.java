package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

	List<User> findAll();

	Optional<User> getById(int login_id);

	void addUser(User u);

	void updateTrainerId(int user_id, int trainer_id);
	
	Optional<List<User>> getUserByTrainer(int trainer_id);

	Optional<User> getByUserId(int user_id);

}
