package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Exercise;

import java.util.List;
import java.util.Optional;

public interface ExerciseService {

	List<Exercise> findAll();

	Optional<Exercise> getById(String exercise_name);

}
