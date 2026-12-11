package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Diet;
import com.demo.TheFitClub.repository.DietRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DietServiceImpl implements DietService{
	
	@Autowired
	private DietRepository dietrepository;

	@Override
	public Optional<List<Diet>> getDietByUser(int user_id) {
		Optional<List<Diet>> dlist=dietrepository.getUserDietById(user_id);
		
		if(dlist.isEmpty()) {
		 return	Optional.empty();
		}
		else	
		return dlist;
	}

	@Override
	public void addDiet(Diet d) {
		dietrepository.save(d);
		
	}

	@Override
	public void updateDiet(Diet d) {
		dietrepository.save(d);
		
	}

	@Override
	public void deleteByDid(int diet_id) {
		dietrepository.deleteById(diet_id);
		
	}
}
