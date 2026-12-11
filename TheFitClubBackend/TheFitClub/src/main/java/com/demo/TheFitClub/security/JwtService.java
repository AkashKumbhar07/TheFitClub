package com.demo.TheFitClub.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final SecretKey key;
	private final long expirationMs;

	public JwtService(@Value("${app.jwt.secret}") String secret,
			@Value("${app.jwt.expiration-minutes:480}") long expirationMinutes) {
		byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
		if (bytes.length < 32) {
			throw new IllegalStateException("app.jwt.secret (JWT_SECRET) must be at least 32 characters");
		}
		this.key = Keys.hmacShaKeyFor(bytes);
		this.expirationMs = expirationMinutes * 60_000L;
	}

	public String generateToken(int loginId, String userName, String role) {
		Date now = new Date();
		return Jwts.builder()
				.subject(userName)
				.claim("login_id", loginId)
				.claim("role", role)
				.issuedAt(now)
				.expiration(new Date(now.getTime() + expirationMs))
				.signWith(key)
				.compact();
	}

	/** Returns the verified claims, or null if the token is invalid or expired. */
	public Claims parse(String token) {
		try {
			return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
		} catch (JwtException | IllegalArgumentException e) {
			return null;
		}
	}
}
