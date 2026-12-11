package com.demo.TheFitClub.repository;

import com.demo.TheFitClub.model.Measurement;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MeasurementRepository extends JpaRepository<Measurement, Integer> {
	
    @Query(value="select * from measurements where user_id =:user_id ORDER BY mdate desc LIMIT 10 OFFSET 1;",nativeQuery=true)
	Optional<List<Measurement>> getMeasurementByUserId(int user_id);
    
    @Query(value="SELECT * FROM measurements WHERE user_id = :user_id LIMIT 1",nativeQuery=true)
	Optional<Measurement> getMeasureById(int user_id);
    
    
	
}
