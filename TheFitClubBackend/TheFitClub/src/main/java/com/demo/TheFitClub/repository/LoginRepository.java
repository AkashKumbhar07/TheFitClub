package com.demo.TheFitClub.repository;

import com.demo.TheFitClub.model.Login;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginRepository extends JpaRepository<Login, Integer>{

	Optional<Login> findByUserName(String userName);

	boolean existsByUserName(String userName);
}
