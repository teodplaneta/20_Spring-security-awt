package es.teod.apirest.securitybase.modelo.service;

import es.teod.apirest.securitybase.modelo.entities.User;

public interface UserService {
	
	User buscarPorUsernameAndPassword(String username, String password);
	User buscarPorId(int idUser);
	User buscarPorUsername(String username);

}
