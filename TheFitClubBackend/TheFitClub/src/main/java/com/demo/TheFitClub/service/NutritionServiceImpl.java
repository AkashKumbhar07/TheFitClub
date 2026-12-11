package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Nutrition;
import com.demo.TheFitClub.repository.NutritionRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NutritionServiceImpl implements NutritionService{
		
	@Autowired
	private NutritionRepository nutritionrepository;

	@Override
	public List<Nutrition> findAll() {
		
		return nutritionrepository.findAll();
	}

	@Override
	public Optional<Nutrition> getNutritionById(String nutri_name) {
		
		return nutritionrepository.getNutritionById(nutri_name);
	}

	@Override
	public List<Nutrition> searchNutritionByName(String nutri_name) {
	
		return nutritionrepository.findByNutritionName(nutri_name);
	}
	
	 
}
