package com.demo.TheFitClub.repository;

import com.demo.TheFitClub.model.Trainer;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Integer> {
	
	@Query(value="select * from trainer where login_id =:trainer_id",nativeQuery=true)
	Optional<Trainer> findByIdTrainer(int trainer_id);
	
	@Query(value="select * from trainer where is_active=1",nativeQuery=true)
	List<Trainer> findAllActive();
	
	

}
