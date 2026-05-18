package com.aptitudementor.auth;
import io.jsonwebtoken.*;import io.jsonwebtoken.security.Keys;import org.springframework.beans.factory.annotation.Value;import org.springframework.stereotype.Component;import javax.crypto.SecretKey;import java.nio.charset.StandardCharsets;import java.util.Date;
@Component
public class JwtUtil {
 @Value("${jwt.secret}") private String secret; @Value("${jwt.access-expiration-ms}") private long accessMs;
 private SecretKey key(){ return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
 public String generateToken(String subject){ long now=System.currentTimeMillis(); return Jwts.builder().subject(subject).issuedAt(new Date(now)).expiration(new Date(now+accessMs)).signWith(key()).compact(); }
 public String extractSubject(String token){ return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload().getSubject(); }
 public boolean isValid(String token){ try{extractSubject(token);return true;}catch(Exception e){return false;} }
}
