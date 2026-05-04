package es.teod.apirest.securitybase.modelo.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import es.teod.apirest.securitybase.jjwtoken.JwtConfig;
import es.teod.apirest.securitybase.modelo.entities.User;

@Service
public class JwtService {
	
    private static final long EXPIRATION_TIME = 86_400_000; // 1 día en milisegundos 60*60*24*1000

    public String generateTokenConUsuario(User user) {
    	Map<String, Object> claims = new HashMap<>();
        claims.put("idUser", user.getIdUser());
        claims.put("rol", user.getRol().name());
        return Jwts.builder()
        		.setClaims(claims)
                .setSubject(user.getUsername()) // Define el sujeto (normalmente el nombre de usuario)
                .setIssuedAt(new Date()) // Fecha de creación del token
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Fecha de expiración
                .signWith(JwtConfig.SECRET_KEY) // Firma con la clave secreta
                .compact();
    }
    
    
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // Define el sujeto (normalmente el nombre de usuario)
                .setIssuedAt(new Date()) // Fecha de creación del token
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Fecha de expiración
                .signWith(JwtConfig.SECRET_KEY) // Firma con la clave secreta
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(JwtConfig.SECRET_KEY)
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String extractUsername(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(JwtConfig.SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }
}

