package com.demo.TheFitClub.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.TheFitClub.model.login;

@Repository
public interface loginRepository extends JpaRepository<login, Integer>{

	Optional<login> findByUserName(String userName);

	boolean existsByUserName(String userName);
}
