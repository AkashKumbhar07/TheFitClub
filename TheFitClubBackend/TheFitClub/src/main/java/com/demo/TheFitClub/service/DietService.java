package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Diet;

import java.util.List;
import java.util.Optional;

public interface DietService {

	Optional<List<Diet>> getDietByUser(int user_id);

	void addDiet(Diet d);

	void updateDiet(Diet d);

	void deleteByDid(int diet_id);

}
