package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Nutrition;

import java.util.List;
import java.util.Optional;

public interface NutritionService {

	List<Nutrition> findAll();

	Optional<Nutrition> getNutritionById(String nutri_name);

	List<Nutrition> searchNutritionByName(String nutri_name);

}
