package es.teod.apirest.securitybase.restcontroller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController

public class EncriptarPassword {
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@GetMapping("/pwd/{contra}")
	public String getMethodName(@PathVariable String contra) {
		String password = passwordEncoder.encode(contra);
		return password;
	}
	

}
