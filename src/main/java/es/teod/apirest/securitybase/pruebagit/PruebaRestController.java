package es.teod.apirest.securitybase.pruebagit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.teod.apirest.securitybase.modelo.dto.AuthRequest;
import es.teod.apirest.securitybase.modelo.dto.AuthResponse;
import es.teod.apirest.securitybase.modelo.entities.User;
import es.teod.apirest.securitybase.modelo.service.JwtService;
import es.teod.apirest.securitybase.modelo.service.UserService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pruebagit")
public class PruebaRestController {
/*	@Autowired
	private  AuthenticationManager authenticationManager;
	*/
	@Autowired
	    private  JwtService jwtService;
	@Autowired
	    private  UserService userService;
	@Autowired
		private PasswordEncoder passwordEncoder;

	 @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest, Authentication auth) {
		  String jwt = null;
			
		  /*
		   * Entrada por Auth Basica: usuario y password en Header Authentication
		   * auth.getPrincipal(), devuelve un User.
		   */
		  System.out.println(auth.getPrincipal());
		  if (auth != null) {
				System.out.println(auth);
				jwt = jwtService.generateToken(auth.getName());
	        	return ResponseEntity.ok(new AuthResponse(jwt).getToken());
			}
			
		  /*
		   * Entrada sin header auth básica: username and password en JSON
		   */
	        User user =userService.buscarPorUsername(authRequest.getUsername());
	        System.out.println("Usuario + " + user);
	        System.out.println("requestbody : " + authRequest);
	        
	        if (user != null && passwordEncoder.matches(authRequest.getPassword(), user.getPassword())){
	        	jwt = jwtService.generateToken(user.getUsername());
	        	return ResponseEntity.ok(new AuthResponse(jwt).getToken());
	        }
	        return ResponseEntity.status(404).body("Usuario o password incorrectos");
	    }
	 
	 @PostMapping("/login")
	    public ResponseEntity<?> logout(@RequestBody AuthRequest authRequest, Authentication auth) {
		  String jwt = null;
			
		  /*
		   * Entrada por Auth Basica: usuario y password en Header Authentication
		   * auth.getPrincipal(), devuelve un User.
		   */
		  System.out.println(auth.getPrincipal());
		  if (auth != null) {
				System.out.println(auth);
				jwt = jwtService.generateToken(auth.getName());
	        	return ResponseEntity.ok(new AuthResponse(jwt).getToken());
			}
			
		  /*
		   * Entrada sin header auth básica: username and password en JSON
		   */
	        User user =userService.buscarPorUsername(authRequest.getUsername());
	        System.out.println("Usuario + " + user);
	        System.out.println("requestbody : " + authRequest);
	        
	        if (user != null && passwordEncoder.matches(authRequest.getPassword(), user.getPassword())){
	        	jwt = jwtService.generateToken(user.getUsername());
	        	return ResponseEntity.ok(new AuthResponse(jwt).getToken());
	        }
	        return ResponseEntity.status(404).body("Usuario o password incorrectos");
	    }
/*
	   
*/
	}
	
	
	

