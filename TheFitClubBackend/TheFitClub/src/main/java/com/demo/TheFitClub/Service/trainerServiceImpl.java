package com.demo.TheFitClub.Service;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.TheFitClub.Repository.trainerRepository;
import com.demo.TheFitClub.Repository.loginRepository;
import com.demo.TheFitClub.model.trainer;

@Service
public class trainerServiceImpl implements trainerService{
	
	@Autowired
	private trainerRepository trainerrepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private loginRepository loginrepository;

	@Override
	public List<trainer> findAll() {
		return trainerrepository.findAll();
	}

	@Override
	public Optional<trainer> getById(int trainer_id) {
		
		return trainerrepository.findByIdTrainer(trainer_id);
	}

	@Override
	public void addTrainer(trainer t) {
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
	public trainer savetr(trainer tr) {
		
		return trainerrepository.save(tr);
	}

	@Override
	public Optional<trainer> getBytrid(int trainer_id) {
	
		return trainerrepository.findById(trainer_id);
	}
	
	
	public trainer acceptTrainerRegistration(int trainer_id) {
        trainer trainer = trainerrepository.findById(trainer_id)
            .orElseThrow(() -> new EntityNotFoundException("Trainer not found"));

        trainer.setIsActive(1);
        return trainerrepository.save(trainer);
    }

    public void rejectTrainerRegistration(int trainer_id) {
        trainerrepository.deleteById(trainer_id);
    }

	@Override
	public List<trainer> findAllActive() {
		
		return trainerrepository.findAllActive();
	}

	
}
