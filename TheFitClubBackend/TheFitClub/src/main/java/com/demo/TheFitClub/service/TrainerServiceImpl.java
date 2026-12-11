package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Trainer;
import com.demo.TheFitClub.repository.LoginRepository;
import com.demo.TheFitClub.repository.TrainerRepository;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class TrainerServiceImpl implements TrainerService{
	
	@Autowired
	private TrainerRepository trainerrepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private LoginRepository loginrepository;

	@Override
	public List<Trainer> findAll() {
		return trainerrepository.findAll();
	}

	@Override
	public Optional<Trainer> getById(int trainer_id) {
		
		return trainerrepository.findByIdTrainer(trainer_id);
	}

	@Override
	public void addTrainer(Trainer t) {
		if (t.getLogin() == null || t.getLogin().getPassword() == null) {
			throw new IllegalArgumentException("Login details are required");
		}
		if (loginrepository.existsByUserName(t.getLogin().getUserName())) {
			throw new DataIntegrityViolationException("Username already taken");
		}
		t.getLogin().setPassword(passwordEncoder.encode(t.getLogin().getPassword()));
		t.getLogin().setRole("trainer");
		trainerrepository.save(t);
		
	}

	@Override
	public Trainer savetr(Trainer tr) {
		
		return trainerrepository.save(tr);
	}

	@Override
	public Optional<Trainer> getBytrid(int trainer_id) {
	
		return trainerrepository.findById(trainer_id);
	}
	
	
	public Trainer acceptTrainerRegistration(int trainer_id) {
        Trainer trainer = trainerrepository.findById(trainer_id)
            .orElseThrow(() -> new EntityNotFoundException("Trainer not found"));

        trainer.setIsActive(1);
        return trainerrepository.save(trainer);
    }

    public void rejectTrainerRegistration(int trainer_id) {
        trainerrepository.deleteById(trainer_id);
    }

	@Override
	public List<Trainer> findAllActive() {
		
		return trainerrepository.findAllActive();
	}

	
}
