package es.teod.apirest.securitybase.jjwtoken;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;

public class JwtConfig {
	// Genera una clave secreta segura
    public static final Key SECRET_KEY = 
    			Keys.secretKeyFor(SignatureAlgorithm.HS256); 
}

