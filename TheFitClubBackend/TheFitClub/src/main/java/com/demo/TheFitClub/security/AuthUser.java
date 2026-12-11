package com.demo.TheFitClub.security;

/** The authenticated caller, taken from the verified JWT. */
public record AuthUser(int loginId, String userName, String role) {
}
