package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Workout;

import java.util.List;
import java.util.Optional;

public interface WorkoutService {

	Optional<List<Workout>> getWorkoutById(int user_id);

	void addWorkout(Workout w);



	Optional<Workout> getById(int workout_id);

	Workout updateWorkout(int workout_id, Workout w);

	Optional<List<Workout>> getWorkoutByWid(int workout_id);

	void deleteByWid(int workout_id);

}
