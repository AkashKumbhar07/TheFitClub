package com.demo.TheFitClub.repository;

import com.demo.TheFitClub.model.Diet;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DietRepository extends JpaRepository<Diet, Integer>{
	
	
	@Query(value="select * from diet where user_id =:user_id",nativeQuery=true)
	Optional<List<Diet>> getUserDietById(int user_id);

}
