package es.teod.apirest.securitybase.modelo.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import es.teod.apirest.securitybase.modelo.entities.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	public Optional<User> findByUsername(String username);
	public User findByUsernameAndPassword(String username, String password);

}
