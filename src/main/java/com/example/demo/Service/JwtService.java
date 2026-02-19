package com.example.demo.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.expirationMs}")
	private long expirationMs;

	private SecretKey  signingKey() {
		return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}

	public String genratetoken(String name) {
		Date date = new Date();

		Date expirydate = new Date(date.getTime() + expirationMs);

		return Jwts.builder().subject(name).issuedAt(date).expiration(expirydate).signWith(signingKey()).compact();
	}

	public String extractUsername(String token) {

		Claims claims = Jwts.parser()
	            .verifyWith(signingKey())
	            .build()
	            .parseSignedClaims(token)
	            .getPayload();

		return claims.getSubject();
	}
	
	public boolean isTokenValid(String token) {
	    try {
	        Jwts.parser()
	            .verifyWith(signingKey())
	            .build()
	            .parseSignedClaims(token);

	        return true;
	    } catch (JwtException | IllegalArgumentException e) {
	        return false;
	    }
	}


}
