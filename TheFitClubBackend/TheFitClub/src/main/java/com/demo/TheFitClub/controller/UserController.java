package com.demo.TheFitClub.controller;

import com.demo.TheFitClub.dto.RegisterUserRequest;
import com.demo.TheFitClub.model.Measurement;
import com.demo.TheFitClub.model.User;
import com.demo.TheFitClub.service.MeasurementService;
import com.demo.TheFitClub.service.UserService;

import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userservice;

	@Autowired
	private MeasurementService measurementservice;

	// ADMIN CAN GET ALL USERS
	@GetMapping("/getUsers")
	public List<User> getAllUsers() {
		return userservice.findAll();
	}

	// USERS DETAILS BY ID
	@PreAuthorize("@guard.isSelfLogin(#login_id)")
	@GetMapping("/getUser/{login_id}")
	public ResponseEntity<Optional<User>> getUser(@PathVariable int login_id) {
		Optional<User> u = userservice.getById(login_id);
		if (u != null)
			// return successful return
			return ResponseEntity.ok(u);
		else
			// returns the message that the data not found
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	// USER REGISTRATION
	@PostMapping("/addUser")
	public ResponseEntity<?> createUser(@Valid @RequestBody RegisterUserRequest req) {
		userservice.register(req);
		return ResponseEntity.ok("Added Successfully");
	}

	@PreAuthorize("@guard.isSelfLogin(#user_id)")
	@PutMapping("/updateUser/{user_id}/{trainer_id}")
	public ResponseEntity<String> updateUserTrainerId(@PathVariable("user_id") int user_id,
			@PathVariable("trainer_id") int trainer_id) {
		Optional<User> ur = userservice.getById(user_id);
		if (ur.isEmpty()) {
			return ResponseEntity.notFound().build();
		} else
			userservice.updateTrainerId(user_id, trainer_id);
		return ResponseEntity.ok("modified successfully");
	}

	// TRAINER WILL GET USERS MESUREMENTS FOR ASSESSMENT.
	@PreAuthorize("@guard.canViewUser(#user_id)")
	@GetMapping("/getUserMeasurements/{user_id}")
	public ResponseEntity<Optional<List<Measurement>>> getUserMeasurements(@PathVariable int user_id) {
		Optional<List<Measurement>> m = java.util.Optional.empty();
		try {
			m = measurementservice.getById(user_id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (m != null)
			// return successful return
			return ResponseEntity.ok(m);
		else
			// returns the message that the data not found
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	// USER WILL UPDATE HIS MEASUREMENTS
	@PreAuthorize("@guard.isSelfUser(#user_id)")
	@PutMapping("/updateMeasurement/{user_id}")
	public ResponseEntity<String> updateMeasurement(@PathVariable("user_id") int user_id, @Valid @RequestBody Measurement m) {
		Optional<User> ur = userservice.getByUserId(user_id);

		if (ur.isEmpty()) {
			return ResponseEntity.notFound().build();
		} else
			measurementservice.updateMeasurement(user_id, m);
		return ResponseEntity.ok("modified successfully");

	}
}
