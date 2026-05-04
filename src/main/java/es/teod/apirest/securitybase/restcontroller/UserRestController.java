package es.teod.apirest.securitybase.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import es.teod.apirest.securitybase.modelo.dto.UserDto;
import es.teod.apirest.securitybase.modelo.entities.User;
import es.teod.apirest.securitybase.modelo.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/apirest/usuarios")
public class UserRestController {
	
	@Autowired
	private UserRepository urepo;
	
	@GetMapping("/")
	public List<UserDto> todos(Authentication auth) {
		System.out.println(auth);
		return urepo.findAll().stream()
				.map((ele) -> UserDto.transform(ele))
				.toList();
				
	}
	

}
