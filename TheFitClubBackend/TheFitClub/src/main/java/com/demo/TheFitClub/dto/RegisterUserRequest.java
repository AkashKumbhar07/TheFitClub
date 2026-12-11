package com.demo.TheFitClub.dto;

import java.time.LocalDate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/** Fields a new user may supply. Role, trainer, subscription and active flag are set by the server. */
public record RegisterUserRequest(
		@NotBlank String name,
		String gender,
		@Email @NotBlank String email,
		LocalDate dob,
		String phoneNo,
		String city,
		String country,
		@PositiveOrZero float weight,
		String fitnessGoal,
		String dietPreference,
		@NotNull @Valid Credentials login) {
}
