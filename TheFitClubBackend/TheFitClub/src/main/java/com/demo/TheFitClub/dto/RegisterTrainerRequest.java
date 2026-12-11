package com.demo.TheFitClub.dto;

import java.time.LocalDate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/** Fields a new trainer may supply. Role and approval (isActive) are set by the server. */
public record RegisterTrainerRequest(
		@NotBlank String name,
		String gender,
		@Email @NotBlank String email,
		LocalDate dob,
		String phoneNo,
		String city,
		String country,
		String specialization,
		@PositiveOrZero int experience,
		String bio,
		@NotNull @Valid Credentials login) {
}
