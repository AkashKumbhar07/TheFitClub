package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Exercise;
import com.demo.TheFitClub.repository.ExerciseRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExerciseServiceImpl implements ExerciseService {
	
	@Autowired
	private ExerciseRepository exercisesrepository;

	@Override
	public List<Exercise> findAll() {
		return exercisesrepository.findAll();
	}

	@Override
	public Optional<Exercise> getById(String exercise_name) {
		return exercisesrepository.findById(exercise_name);
	}
}
