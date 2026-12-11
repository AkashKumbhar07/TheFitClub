package com.demo.TheFitClub.repository;

import com.demo.TheFitClub.model.Workout;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Integer> {
	
	@Query(value="select * from workout where user_id =:user_id",nativeQuery=true)
	Optional<List<Workout>> getWorkoutByUserId(int user_id);
	
	@Query(value="select * from workout where workout_id =:workout_id",nativeQuery=true)
	Optional<List<Workout>> getWorkoutByWid(int workout_id);
	
	

}
