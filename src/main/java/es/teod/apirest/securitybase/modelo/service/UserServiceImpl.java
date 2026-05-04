package es.teod.apirest.securitybase.modelo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import es.teod.apirest.securitybase.modelo.entities.User;
import es.teod.apirest.securitybase.modelo.repository.UserRepository;
@Service
public class UserServiceImpl implements UserDetailsService, UserService{
	@Autowired
	private UserRepository urepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		return urepo.findByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException("User not found"));
		
		
		
	}

	@Override
	public User buscarPorUsernameAndPassword(String username, String password) {
		// TODO Auto-generated method stub
		return urepo.findByUsernameAndPassword(username, password);
	}

	@Override
	public User buscarPorId(int idUser) {
		// TODO Auto-generated method stub
		return urepo.findById(idUser).orElse(null);
	}

	
	@Override
	public User buscarPorUsername(String username) {
		// TODO Auto-generated method stub
		return urepo.findByUsername(username).orElse(null);
	}

}
