package com.demo.TheFitClub.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.TheFitClub.Service.loginService;
import com.demo.TheFitClub.model.login;
import com.demo.TheFitClub.security.JwtService;
import com.demo.TheFitClub.security.LoginRequest;
import com.demo.TheFitClub.security.LoginResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
public class loginController {

	@Autowired
	private loginService loginservice;

	@Autowired
	private JwtService jwtService;

	@PostMapping
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
		return loginservice.authenticate(request.userName(), request.password())
				.map(l -> ResponseEntity.ok(toResponse(l)))
				.orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
	}

	private LoginResponse toResponse(login l) {
		String token = jwtService.generateToken(l.getLogin_id(), l.getUserName(), l.getRole());
		return new LoginResponse(token, l.getLogin_id(), l.getUserName(), l.getRole());
	}

}
