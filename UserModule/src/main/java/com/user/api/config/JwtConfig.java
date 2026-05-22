package com.user.api.config;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.SignatureException;
import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.user.api.model.JwtResponse;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtConfig {
	
	SecretKey key = Jwts.SIG.HS256.key().build();
	SecretKey k = Jwts.SIG.HS256.key().build();
	String secret = Encoders.BASE64.encode(key.getEncoded());
	
	public String generateToke(String userName) {
		return Jwts.builder()
				.subject(userName)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 1000*60*2))
				.signWith(key)
				.compact();
	}
	
	public JwtResponse validateToken(String token) {
		JwtResponse jwtResponse = new JwtResponse();
		jwtResponse.setValid(false);
		try {
			Jws<Claims> token12 = Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
			System.out.println("token12 :" + token12.getPayload());
			System.out.println("token :"+ token12);
			if (token12 != null && !token12.getPayload().isEmpty() && 
					token12.getPayload().getExpiration()
			        .compareTo(token12.getPayload().getIssuedAt()) >= 0) {
				jwtResponse.setMessage("Jwt token has been expired");
				jwtResponse.setValid(false);
				return jwtResponse;
			}
			jwtResponse.setValid(true);
		} catch (ExpiredJwtException e) {
		    jwtResponse.setMessage("Jwt token has been expired");
		} catch (UnsupportedJwtException |MalformedJwtException  |IllegalArgumentException e) {
			jwtResponse.setMessage("Unsppoted jwt token or token is empty or null");
		} catch (JwtException e) {
			jwtResponse.setMessage("Error occured while processing jwt token"+ e.getMessage());
		}
		return jwtResponse;
	}

}
