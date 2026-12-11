package com.demo.TheFitClub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record Credentials(@NotBlank String userName, @NotBlank @Size(min = 6, max = 100) String password) {
}
