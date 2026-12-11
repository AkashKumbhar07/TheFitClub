package com.demo.TheFitClub.service;

import com.demo.TheFitClub.dto.RegisterTrainerRequest;
import com.demo.TheFitClub.model.Trainer;

import java.util.List;
import java.util.Optional;

public interface TrainerService {

	List<Trainer> findAll();

	Optional<Trainer> getById(int trainer_id);

	void register(RegisterTrainerRequest req);

	Trainer savetr(Trainer tr);

	Optional<Trainer> getBytrid(int trainer_id);

	Trainer acceptTrainerRegistration(int trainer_id);

	void rejectTrainerRegistration(int trainer_id);

	List<Trainer> findAllActive();

}
