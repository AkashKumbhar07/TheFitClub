package com.demo.TheFitClub.repository;

import com.demo.TheFitClub.model.Nutrition;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface NutritionRepository extends JpaRepository<Nutrition, String> {
	
	@Query(value="select * from nutrition where nutri_name =:nutri_name",nativeQuery=true)
	Optional<Nutrition> getNutritionById(String nutri_name);
	
	@Query(value="select * from nutrition where nutri_name like %:nutri_name%",nativeQuery=true)
	List<Nutrition> findByNutritionName(String nutri_name);

}
