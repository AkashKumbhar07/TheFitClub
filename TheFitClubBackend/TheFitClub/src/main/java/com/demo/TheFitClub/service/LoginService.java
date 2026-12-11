package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Login;

import java.util.Optional;

public interface LoginService {

	Optional<Login> authenticate(String userName, String password);

}
