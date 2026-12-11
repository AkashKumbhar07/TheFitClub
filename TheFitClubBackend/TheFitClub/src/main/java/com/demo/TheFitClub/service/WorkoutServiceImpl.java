package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Workout;
import com.demo.TheFitClub.repository.WorkoutRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WorkoutServiceImpl implements WorkoutService {
	
	@Autowired
	private WorkoutRepository workoutrepository;

	@Override
	public Optional<List<Workout>> getWorkoutById(int user_id) {
		Optional<List<Workout>> wlist=workoutrepository.getWorkoutByUserId(user_id);
		
		if(wlist.isEmpty()) {
			return Optional.empty();
		}
		else
		return wlist;
	}

	@Override
	public void addWorkout(Workout w) {
		System.out.println(w);
		workoutrepository.save(w);
		
	}


	@Override
	public Optional<Workout> getById(int workout_id) {
		
		return workoutrepository.findById(workout_id);
	}

	@Override
	public Workout updateWorkout(int workout_id, Workout w) {
		Optional<Workout> existingWorkout = workoutrepository.findById(workout_id);
		
		if(existingWorkout.isPresent()) {
			Workout existingWork = existingWorkout.get();
			
			existingWork.setExercise_name(w.getExercise_name());
			existingWork.setSets(w.getSets());
			existingWork.setRepetations(w.getRepetations());
			existingWork.setRest(w.getRest());
			existingWork.setPhase(w.getPhase());
		
			
			return workoutrepository.save(existingWork);
		}else
		return null;
		
	}

	@Override
	public Optional<List<Workout>> getWorkoutByWid(int workout_id) {
		Optional<List<Workout>> wlist= workoutrepository.getWorkoutByWid(workout_id);
		
		if(wlist.isEmpty()) {
			return Optional.empty();
		}else
		return wlist;
	}

	@Override
	public void deleteByWid(int workout_id) {
		workoutrepository.deleteById(workout_id);
		
	}
}
