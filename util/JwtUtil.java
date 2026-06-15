package employee.management.util;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import employee.management.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	
	private static final String SECRET_KEY = "mySecretKeyForJwtAuthenticationProject123456789123456789123456789";

	private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; // 24 hours

	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	}

	public String generateToken(User user) {

		Map<String, Object> claims = new HashMap<>();

		claims.put("userId", user.getUserId());
		claims.put("username", user.getUsername());
		claims.put("role", user.getRole());

		return Jwts.builder().claims(claims).subject(user.getUsername()).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)).signWith(getSigningKey()).compact();
	}

	public Claims extractClaims(String token) {

		return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
	}

	public boolean isTokenValid(String token) {

		try {
			extractClaims(token);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public String extractUsername(String token) {

		return extractClaims(token).getSubject();
	}

	public Long extractUserId(String token) {

		Claims claims = extractClaims(token);

		Object userId = claims.get("userId");

		if (userId instanceof Integer) {
			return ((Integer) userId).longValue();
		}

		return ((Number) userId).longValue();
	}
	
//	public String extractUserId(String token) {
//
//	    Claims claims = extractClaims(token);
//
//	    return claims.get("userId", String.class);
//	}
}