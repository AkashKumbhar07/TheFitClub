package com.demo.TheFitClub.security;

public record LoginResponse(String token, int login_id, String userName, String role) {
}
