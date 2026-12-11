package com.demo.TheFitClub.repository;

import com.demo.TheFitClub.model.Certificate;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Integer>{
	
	@Query(value="select * from certificates where trainer_id =:trainer_id",nativeQuery=true)
	List<Certificate> findByTrainerId(int trainer_id);

}
