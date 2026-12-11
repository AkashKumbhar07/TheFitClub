package com.demo.TheFitClub.controller;

import com.demo.TheFitClub.model.Diet;
import com.demo.TheFitClub.model.Nutrition;
import com.demo.TheFitClub.model.User;
import com.demo.TheFitClub.service.DietService;
import com.demo.TheFitClub.service.NutritionService;
import com.demo.TheFitClub.service.UserService;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/diet")
public class DietController {

	@Autowired
	private NutritionService nutritionservice;

	@Autowired
	private DietService dietservice;

	@Autowired
	private UserService userservice;

	// TRAINER CAN GET NUTRITION FROM HERE
	@GetMapping("/getNutrition")
	public List<Nutrition> getAllNutrition() {
		return nutritionservice.findAll();
	}

	// TRAINER CAN ADD NUTRITION TO DIET TABLE OF USER;
	@GetMapping("/getNutrition/{nutri_name}")
	public ResponseEntity<Optional<Nutrition>> getNutritionById(@PathVariable String nutri_name) {
		Optional<Nutrition> n = java.util.Optional.empty();
		try {
			n = nutritionservice.getNutritionById(nutri_name);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (n != null)
			// return successful return
			return ResponseEntity.ok(n);
		else
			// returns the message that the data not found
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	// TRAINER CAN FETCH DIET BY USER
	@PreAuthorize("@guard.canViewUser(#user_id)")
	@GetMapping("/getDiet/{user_id}")
	public ResponseEntity<Optional<List<Diet>>> getDietByUser(@PathVariable int user_id) {
		Optional<List<Diet>> d = java.util.Optional.empty();
		try {
			d = dietservice.getDietByUser(user_id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (d != null)
			// return successful return
			return ResponseEntity.ok(d);
		else
			// returns the message that the data not found
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	// TRAINER CAN ADD DIET TO CLIENT
	@PreAuthorize("@guard.isTrainerOfUser(#user_id)")
	@PostMapping("/addDiet/{user_id}")
	public ResponseEntity<String> addDiet(@PathVariable("user_id") int user_id, @Valid @RequestBody Diet d) {
		Optional<User> u = userservice.getByUserId(user_id);

		if (u.isEmpty()) {
			return ResponseEntity.notFound().build();
		} else

			d.setUser_id(user_id);
		dietservice.addDiet(d);
		return ResponseEntity.ok("Added Successfully");

	}

	// DELETE DIET OF USER BY TRAINER
	@PreAuthorize("@guard.isTrainerOfDiet(#diet_id)")
	@DeleteMapping("/deleteDiet/{diet_id}")
	public ResponseEntity<String> deleteDiet(@PathVariable int diet_id) {
		dietservice.deleteByDid(diet_id);
		return ResponseEntity.ok("Deleted successfully");

	}

	// SEARCH BY NAME NUTRITION
	@GetMapping("/dietSearch/{nutri_name}")
	public ResponseEntity<List<Nutrition>> searchNutritionByName(@PathVariable("nutri_name") String nutri_name) {
		System.out.println(nutri_name);
		List<Nutrition> nutrition = nutritionservice.searchNutritionByName(nutri_name);
		return ResponseEntity.ok(nutrition);
	}
}
