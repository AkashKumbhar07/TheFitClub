package com.demo.TheFitClub.controller;

import com.demo.TheFitClub.model.Exercise;
import com.demo.TheFitClub.model.Workout;
import com.demo.TheFitClub.service.ExerciseService;
import com.demo.TheFitClub.service.WorkoutService;

import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/workout")
public class WorkoutController {

	@Autowired
	private ExerciseService exercisesservice;

	@Autowired
	private WorkoutService workoutservice;

	

	// GET ALL EXERCISES
	@GetMapping("/getExercise")
	public List<Exercise> getAllExercises() {
		return exercisesservice.findAll();
	}

	// TRAINER CAN FETCH EXERCISE BY ID
	@GetMapping("/exercises/{exercise_name}")
	public ResponseEntity<Optional<Exercise>> getExercise(@PathVariable String exercise_name) {
		Optional<Exercise> w = java.util.Optional.empty();
		try {
			w = exercisesservice.getById(exercise_name);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (w != null)
			// return successful return
			return ResponseEntity.ok(w);
		else
			// returns the message that the data not found
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	@PreAuthorize("@guard.canViewUser(#user_id)")
	@GetMapping("/getWorkoutById/{user_id}")
	public ResponseEntity<Optional<List<Workout>>> getWorkoutById(@PathVariable int user_id) {
		Optional<List<Workout>> w = java.util.Optional.empty();
		try {
			w = workoutservice.getWorkoutById(user_id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (w != null)
			// return successful return
			return ResponseEntity.ok(w);
		else
			// returns the message that the data not found
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	// GET WORKOUT BY WORKOUT ID
	@PreAuthorize("@guard.isTrainerOfWorkout(#workout_id)")
	@GetMapping("/getWorkoutByWid/{workout_id}")
	public ResponseEntity<Optional<List<Workout>>> getWorkoutByWid(@PathVariable int workout_id) {
		Optional<List<Workout>> w = java.util.Optional.empty();
		try {
			w = workoutservice.getWorkoutByWid(workout_id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (w != null)
			// return successful return
			return ResponseEntity.ok(w);
		else
			// returns the message that the data not found
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	// TRAINER CAN ADD WORKOUT TO PERTICULAR USER
	@PreAuthorize("@guard.isTrainerOfUser(#w.user_id)")
	@PostMapping("/addWorkout")
	public ResponseEntity<String> addWorkout(@Valid @RequestBody Workout w) {

		workoutservice.addWorkout(w);
		return ResponseEntity.ok("Added Successfully");

	}

	// UPDATE WORKOUT OF USER BY TRAINER
	@PreAuthorize("@guard.isTrainerOfWorkout(#workout_id)")
	@PutMapping("/updateWorkout/{workout_id}")
	public ResponseEntity<String> updateWorkout(@PathVariable("workout_id") int workout_id, @RequestBody Workout w) {
		Optional<Workout> ur = workoutservice.getById(workout_id);

		if (ur.isEmpty()) {
			return ResponseEntity.notFound().build();
		} else
			workoutservice.updateWorkout(workout_id, w);
		return ResponseEntity.ok("modified successfully");

	}

	// DELETE WORKOUT OF USER BY TRAINER
	@PreAuthorize("@guard.isTrainerOfWorkout(#workout_id)")
	@DeleteMapping("/deleteWorkout/{workout_id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int workout_id) {
		workoutservice.deleteByWid(workout_id);
		return ResponseEntity.ok("Deleted successfully");

	}

}
